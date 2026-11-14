package lk.ijse.containermanagementsystem.model;

import java.time.LocalDate;

public class Quotation {
    private int quotationId;
    private int customerId;
    private int userId;
    private LocalDate quotationDate;
    private LocalDate validUntil;
    private String status;
    private double totalAmount;

    public Quotation() {
    }

    public Quotation(int quotationId, int customerId, int userId, LocalDate quotationDate, LocalDate validUntil, String status, double totalAmount) {
        this.quotationId = quotationId;
        this.customerId = customerId;
        this.userId = userId;
        this.quotationDate = quotationDate;
        this.validUntil = validUntil;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public int getQuotationId() {
        return quotationId;
    }

    public void setQuotationId(int quotationId) {
        this.quotationId = quotationId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDate getQuotationDate() {
        return quotationDate;
    }

    public void setQuotationDate(LocalDate quotationDate) {
        this.quotationDate = quotationDate;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(LocalDate validUntil) {
        this.validUntil = validUntil;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "Quotation{" + "quotationId=" + quotationId + ", customerId=" + customerId + ", userId=" + userId + ", quotationDate=" + quotationDate + ", validUntil=" + validUntil + ", status=" + status + ", totalAmount=" + totalAmount + '}';
    }
    
    
}
