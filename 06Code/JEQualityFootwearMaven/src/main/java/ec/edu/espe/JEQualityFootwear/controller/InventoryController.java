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
                                 String section, String color, String sizeText, String actor) {
        return createProduct(productId, name, priceText, stockText, section, "General", color, sizeText, actor);
    }

    public Product createProduct(String productId, String name, String priceText, String stockText,
                                 String section, String categoryName, String color, String sizeText, String actor) {
        if (!ValidationUtils.isNotBlank(productId) || !ValidationUtils.isNotBlank(name) || !ValidationUtils.isNotBlank(color)) {
            throw new IllegalArgumentException("Complete codigo, modelo y color del producto.");
        }
        String cleanCode = productId.trim().toUpperCase();
        String cleanName = name.trim();
        String cleanColor = color.trim();
        String cleanSection = ValidationUtils.isNotBlank(section) ? section.trim() : "";

        Inventory inventory = systemController.getInventory();
        if (inventory.isProductCodeTaken(cleanCode, null)) {
            throw new IllegalArgumentException("Ya existe un producto con el codigo '" + cleanCode + "'.");
        }
        if (inventory.isProductNameTaken(cleanName, null)) {
            throw new IllegalArgumentException("Ya existe un producto registrado con el modelo '" + cleanName + "'.");
        }

        float price = parsePrice(priceText);
        int size = parseSize(sizeText, cleanSection);
        int stock;
        try {
            stock = Integer.parseInt(stockText.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("El stock inicial debe ser un numero entero valido.");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }

        String safeCatName = ValidationUtils.isNotBlank(categoryName) ? categoryName.trim() : "General";
        Category category = new Category(safeCatName, cleanSection);
        Product product = new Product(cleanCode, cleanName, price, stock, category, cleanColor, size);
        inventory.addProduct(product);

        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        systemController.registerAuditEvent("NUEVO_PRODUCTO", "Inventario", safeActor,
                "Producto creado: [" + product.getProductId() + "] " + product.getName());
        systemController.saveAll();
        return product;
    }

    public void updateProduct(String productId, String name, String priceText, String color, String sizeText, String actor) {
        Product product = systemController.getInventory().findProduct(productId);
        if (product == null) {
            throw new IllegalArgumentException("Producto no encontrado.");
        }
        String section = product.getCategory() != null ? product.getCategory().getGender() : "Hombres";
        String subCategory = product.getCategory() != null ? product.getCategory().getCategoryName() : "General";
        updateProduct(productId, productId, name, section, subCategory, sizeText, color, priceText, actor);
    }

    public void updateProduct(String originalProductId, String newProductId, String name, String section,
                              String sizeText, String color, String priceText, String actor) {
        Product product = systemController.getInventory().findProduct(originalProductId);
        if (product == null) {
            throw new IllegalArgumentException("Producto no encontrado.");
        }
        String existingCategoryName = product.getCategory() != null ? product.getCategory().getCategoryName() : "General";
        updateProduct(originalProductId, newProductId, name, section, existingCategoryName, sizeText, color, priceText, actor);
    }

    public void updateProduct(String originalProductId, String newProductId, String name, String section,
                              String categoryName, String sizeText, String color, String priceText, String actor) {
        Inventory inventory = systemController.getInventory();
        Product product = inventory.findProduct(originalProductId);
        if (product == null) {
            throw new IllegalArgumentException("Producto no encontrado.");
        }
        if (!ValidationUtils.isNotBlank(newProductId)) {
            throw new IllegalArgumentException("El codigo del producto no puede estar vacio.");
        }
        if (!ValidationUtils.isNotBlank(name)) {
            throw new IllegalArgumentException("El modelo / nombre del producto no puede estar vacio.");
        }
        if (!ValidationUtils.isNotBlank(color)) {
            throw new IllegalArgumentException("El color del producto no puede estar vacio.");
        }

        String cleanCode = newProductId.trim().toUpperCase();
        String cleanName = name.trim();
        String cleanColor = color.trim();
        String cleanSection = ValidationUtils.isNotBlank(section) ? section.trim() : "";
        String cleanSubCat = ValidationUtils.isNotBlank(categoryName) ? categoryName.trim() : "General";

        if (inventory.isProductCodeTaken(cleanCode, product)) {
            throw new IllegalArgumentException("El codigo '" + cleanCode + "' ya pertenece a otro producto.");
        }
        if (inventory.isProductNameTaken(cleanName, product)) {
            throw new IllegalArgumentException("El modelo '" + cleanName + "' ya esta registrado en otro producto.");
        }

        int size = parseSize(sizeText, cleanSection);
        float price = parsePrice(priceText);
        Category updatedCategory = new Category(cleanSubCat, cleanSection);

        String oldCode = product.getProductId();
        product.setProductId(cleanCode);
        product.setName(cleanName);
        product.assignCategory(updatedCategory);
        product.setSize(size);
        product.setColor(cleanColor);
        product.setPrice(price);

        // Keep existing promotion references in sync if the product code changed
        int promosUpdated = systemController.getPromotionCalendar().replaceProductCodeInPromotions(oldCode, cleanCode);

        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        String detail = "Producto editado: [" + oldCode + " -> " + cleanCode + "] " + cleanName;
        if (promosUpdated > 0) {
            detail += " (" + promosUpdated + " promocion(es) sincronizadas)";
        }
        systemController.registerAuditEvent("EDICION_PRODUCTO", "Inventario", safeActor, detail);
        systemController.saveAll();
    }

    public void deleteProduct(String productId, String actor) {
        Inventory inventory = systemController.getInventory();
        Product product = inventory.findProduct(productId);
        if (product == null) {
            throw new IllegalArgumentException("Producto no encontrado.");
        }
        inventory.removeProduct(product.getProductId());
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        systemController.registerAuditEvent("ELIMINACION_PRODUCTO", "Inventario", safeActor,
                "Producto eliminado: [" + product.getProductId() + "] " + product.getName());
        systemController.saveAll();
    }

    private float parsePrice(String priceText) {
        if (!ValidationUtils.isNotBlank(priceText)) {
            throw new IllegalArgumentException("Ingrese el precio base del producto.");
        }
        float price;
        try {
            price = Float.parseFloat(priceText.trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("El precio debe ser un valor numerico valido (ej. 49.90).");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor a $0.00.");
        }
        return price;
    }

    private int parseSize(String sizeText, String section) {
        if (!ValidationUtils.isNotBlank(sizeText)) {
            throw new IllegalArgumentException("Ingrese la talla del producto.");
        }
        int size;
        try {
            size = Integer.parseInt(sizeText.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("La talla debe ser un numero entero valido.");
        }
        boolean isAccessory = "Accesorios".equalsIgnoreCase(section);
        if (isAccessory && size < 0) {
            throw new IllegalArgumentException("La talla de un accesorio no puede ser negativa (use 0 si es talla unica).");
        }
        if (!isAccessory && size <= 0) {
            throw new IllegalArgumentException("La talla para calzado debe ser mayor a 0.");
        }
        return size;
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