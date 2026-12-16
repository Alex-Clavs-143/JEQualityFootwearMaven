package ec.edu.espe.JEQualityFootwear.model;

import java.util.Date;

public class StockMovement {
    private String movementId;
    private String productId;
    private String productName;
    private String type;
    private int quantity;
    private int previousStock;
    private int newStock;
    private String reference;
    private Date date;

    public StockMovement() {
        this.date = new Date();
    }

    public StockMovement(String productId, String productName, String type, int quantity, int previousStock, int newStock, String reference) {
        this.movementId = "MOV-" + System.currentTimeMillis();
        this.productId = productId;
        this.productName = productName;
        this.type = type;
        this.quantity = quantity;
        this.previousStock = previousStock;
        this.newStock = newStock;
        this.reference = reference;
        this.date = new Date();
    }

    public String getMovementId() { return movementId; }
    public void setMovementId(String movementId) { this.movementId = movementId; }
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public int getPreviousStock() { return previousStock; }
    public void setPreviousStock(int previousStock) { this.previousStock = previousStock; }
    public int getNewStock() { return newStock; }
    public void setNewStock(int newStock) { this.newStock = newStock; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}