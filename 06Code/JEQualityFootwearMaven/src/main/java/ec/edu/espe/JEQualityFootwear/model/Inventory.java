package ec.edu.espe.JEQualityFootwear.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

public class Inventory {
    private List<Product> products;
    private Date lastAuditDate;
    private boolean suppressMovementLog = false;

    public Inventory() {
        this.products = new ArrayList<>();
        this.lastAuditDate = new Date();
    }

    public void addProduct(Product product) {
        if (product != null && findProduct(product.getProductId()) == null) {
            products.add(product);
        }
    }

    public boolean removeProduct(String productId) {
        Product target = findProduct(productId);
        if (target != null) {
            return products.remove(target);
        }
        return false;
    }

    public Product findProduct(String productId) {
        if (productId == null) {
            return null;
        }
        String target = productId.trim();
        for (Product product : products) {
            if (product.getProductId().equalsIgnoreCase(target)) {
                return product;
            }
        }
        return null;
    }

    public boolean isProductCodeTaken(String productId, Product exclude) {
        if (productId == null || productId.trim().isEmpty()) {
            return false;
        }
        String target = productId.trim();
        for (Product product : products) {
            if (product != exclude && product.getProductId().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    public boolean isProductNameTaken(String name, Product exclude) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        String target = name.trim();
        for (Product product : products) {
            if (product != exclude && product.getName().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    public int checkStock(Product product) {
        if (product != null) {
            return product.getCurrentStock();
        }
        return 0;
    }

    public List<Product> filterBySection(String genderSection) {
        List<Product> filtered = new ArrayList<>();
        if (genderSection == null) {
            return filtered;
        }
        for (Product product : products) {
            if (product.getCategory() != null &&
                product.getCategory().getGender().equalsIgnoreCase(genderSection)) {
                filtered.add(product);
            }
        }
        return filtered;
    }

    public boolean performAudit(String productId, int physicalCount) {
        Product product = findProduct(productId);
        if (product != null && physicalCount >= 0) {
            int prevStock = product.getCurrentStock();
            int diff = physicalCount - prevStock;
            product.setCurrentStock(physicalCount);

            String detail = (diff == 0)
                    ? "Auditoria fisica sin diferencia de stock"
                    : "Auditoria fisica de stock (" + (diff > 0 ? "+" + diff : diff) + " unidades)";

            if (!suppressMovementLog) {
                MongoDataManager.recordStockMovement(new StockMovement(
                        product.getProductId(),
                        product.getName(),
                        "AJUSTE_AUDITORIA",
                        Math.abs(diff),
                        prevStock,
                        physicalCount,
                        detail
                ));
            }
            this.lastAuditDate = new Date();
            return true;
        }
        return false;
    }

    public List<Product> getBestSellingProducts() {
        List<Product> sorted = new ArrayList<>(products);
        sorted.sort(Comparator.comparingInt(Product::getUnitsSold).reversed());
        return sorted;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        if (products == null) {
            throw new IllegalArgumentException("El inventario no debe aceptar una lista de productos null");
        }
        this.products = products;
    }

    public Date getLastAuditDate() {
        return lastAuditDate;
    }

    public void setLastAuditDate(Date lastAuditDate) {
        if (lastAuditDate == null) {
            throw new IllegalArgumentException("La fecha de auditoria no debe aceptar valores null");
        }
        this.lastAuditDate = lastAuditDate;
    }

    public void setSuppressMovementLog(boolean suppressMovementLog) {
        this.suppressMovementLog = suppressMovementLog;
    }

    @Override
    public String toString() {
        return "Inventory{" + "totalModelos=" + products.size() + ", ultimaAuditoria=" + lastAuditDate + '}';
    }
}