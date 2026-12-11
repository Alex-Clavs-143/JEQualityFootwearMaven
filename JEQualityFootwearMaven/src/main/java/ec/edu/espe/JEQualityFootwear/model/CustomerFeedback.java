package ec.edu.espe.JEQualityFootwear.model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class CustomerFeedback {
    private String reviewId;
    private String productId;
    private String productName;
    private int customerCode;
    private String customerName;
    private int rating;
    private String comment;
    private String reviewDate;

    public CustomerFeedback(String reviewId, String productId, String productName, int customerCode,
                            String customerName, int rating, String comment, String reviewDate) {
        this.reviewId = reviewId;
        this.productId = productId;
        this.productName = productName;
        this.customerCode = customerCode;
        this.customerName = customerName;
        setRating(rating);
        setComment(comment);
        this.reviewDate = (reviewDate == null || reviewDate.isBlank())
                ? new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date())
                : reviewDate;
    }

    public String getReviewId() { return reviewId; }
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getCustomerCode() { return customerCode; }
    public String getCustomerName() { return customerName; }
    public int getRating() { return rating; }
    public void setRating(int rating) {
        if (rating < 1 || rating > 5) throw new IllegalArgumentException("La calificacion debe estar entre 1 y 5 estrellas");
        this.rating = rating;
    }
    public String getComment() { return comment; }
    public void setComment(String comment) {
        if (comment == null || comment.trim().isEmpty()) throw new IllegalArgumentException("El comentario no puede estar vacio");
        this.comment = comment.trim();
    }
    public String getReviewDate() { return reviewDate; }
}