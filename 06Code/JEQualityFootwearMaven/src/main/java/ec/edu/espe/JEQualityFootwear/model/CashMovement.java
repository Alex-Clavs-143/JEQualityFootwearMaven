package ec.edu.espe.JEQualityFootwear.model;

import java.util.Date;

public class CashMovement {
    private String movementId;
    private String type;
    private float amount;
    private float previousBalance;
    private float newBalance;
    private String concept;
    private Date date;

    public CashMovement() {
        this.date = new Date();
    }

    public CashMovement(String type, float amount, float previousBalance, float newBalance, String concept) {
        this.movementId = "CAJA-" + System.currentTimeMillis();
        this.type = type;
        this.amount = amount;
        this.previousBalance = previousBalance;
        this.newBalance = newBalance;
        this.concept = concept;
        this.date = new Date();
    }

    public String getMovementId() { return movementId; }
    public String getType() { return type; }
    public float getAmount() { return amount; }
    public float getPreviousBalance() { return previousBalance; }
    public float getNewBalance() { return newBalance; }
    public String getConcept() { return concept; }
    public Date getDate() { return date; }
}