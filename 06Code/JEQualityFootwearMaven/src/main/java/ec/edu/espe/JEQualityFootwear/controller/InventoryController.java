package ec.edu.espe.JEQualityFootwear.controller;

import ec.edu.espe.JEQualityFootwear.model.Category;
import ec.edu.espe.JEQualityFootwear.model.CustomerFeedback;
import ec.edu.espe.JEQualityFootwear.model.Inventory;
import ec.edu.espe.JEQualityFootwear.model.Product;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InventoryController {

    private final SystemController systemController;

    public InventoryController(SystemController systemController) {
        this.systemController = systemController;
    }

    public List<Product> getProductsBySection(String sectionFilter) {
        Inventory inventory = systemController.getInventory();
        if (sectionFilter == null || "TODAS".equalsIgnoreCase(sectionFilter.trim())) {
            return new ArrayList<>(inventory.getProducts());
        }
        return inventory.filterBySection(sectionFilter.trim());
    }

    public Product createProduct(String productId, String name, String priceText, String stockText,
                                 String section, String categoryName, String color, String sizeText, String actor) {
        if (!ValidationUtils.isNotBlank(productId) || !ValidationUtils.isNotBlank(name) || !ValidationUtils.isNotBlank(color)) {
            throw new IllegalArgumentException("Complete codigo, nombre y color del producto.");
        }
        Inventory inventory = systemController.getInventory();
        if (inventory.findProduct(productId.trim()) != null) {
            throw new IllegalArgumentException("Ya existe un producto con el codigo: " + productId.trim());
        }
        float price;
        int stock;
        int size;
        try {
            price = Float.parseFloat(priceText.trim().replace(",", "."));
            stock = Integer.parseInt(stockText.trim());
            size = Integer.parseInt(sizeText.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Precio, stock y talla deben ser valores numericos validos.");
        }
        if (price <= 0 || stock < 0 || size <= 0) {
            throw new IllegalArgumentException("Precio y talla deben ser mayores a 0, y el stock no puede ser negativo.");
        }

        String safeCatName = ValidationUtils.isNotBlank(categoryName) ? categoryName.trim() : "General";
        Category category = new Category(safeCatName, section);
        Product product = new Product(productId.trim().toUpperCase(), name.trim(), price, stock, category, color.trim(), size);
        inventory.addProduct(product);

        systemController.registerAuditEvent("NUEVO_PRODUCTO", "Inventario", actor,
                "Producto creado: [" + product.getProductId() + "] " + product.getName());
        systemController.saveAll();
        return product;
    }

    public void updateProduct(String productId, String name, String priceText, String color, String sizeText, String actor) {
        Product product = systemController.getInventory().findProduct(productId);
        if (product == null) {
            throw new IllegalArgumentException("Producto no encontrado.");
        }
        float price;
        int size;
        try {
            price = Float.parseFloat(priceText.trim().replace(",", "."));
            size = Integer.parseInt(sizeText.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Precio y talla deben ser valores numericos validos.");
        }
        if (!ValidationUtils.isNotBlank(name) || !ValidationUtils.isNotBlank(color) || price <= 0 || size <= 0) {
            throw new IllegalArgumentException("Verifique que los datos del producto sean validos.");
        }

        product.setName(name.trim());
        product.setPrice(price);
        product.setColor(color.trim());
        product.setSize(size);

        systemController.registerAuditEvent("EDICION_PRODUCTO", "Inventario", actor,
                "Producto editado: [" + productId + "] " + product.getName());
        systemController.saveAll();
    }

    public void auditProductStock(String productId, int physicalCount, String actor) {
        if (physicalCount < 0) {
            throw new IllegalArgumentException("El stock fisico no puede ser negativo.");
        }
        Product product = systemController.getInventory().findProduct(productId);
        if (product == null) {
            throw new IllegalArgumentException("Producto no encontrado.");
        }
        int previousStock = product.getCurrentStock();
        if (!systemController.getInventory().performAudit(productId, physicalCount)) {
            throw new IllegalArgumentException("No se pudo ejecutar la auditoria fisica.");
        }
        systemController.registerAuditEvent("AUDITORIA_STOCK", "Inventario", actor,
                "Producto [" + productId + "]: " + previousStock + " -> " + physicalCount);
        systemController.saveAll();
    }

    public void addCustomerFeedback(int customerCode, String customerName, String productId, int rating, String comment) {
        Product product = systemController.getInventory().findProduct(productId);
        if (product == null) {
            throw new IllegalArgumentException("Seleccione un producto valido para calificar.");
        }
        String reviewId = "REV-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        CustomerFeedback feedback = new CustomerFeedback(
                reviewId, product.getProductId(), product.getName(), customerCode, customerName, rating, comment, null
        );
        systemController.addCustomerFeedback(feedback);
    }
}