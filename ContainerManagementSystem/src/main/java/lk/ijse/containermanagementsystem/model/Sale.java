package lk.ijse.containermanagementsystem.model;

import java.time.LocalDate;

public class Sale {
    private int saleId;
    private int customerId;
    private int userId;
    private Integer quotationId;
    private LocalDate saleDate;
    private double discount;
    private double totalAmount;
    private String paymentStatus;

    public Sale() {
    }

    public Sale(int saleId, int customerId, int userId, Integer quotationId, LocalDate saleDate, double discount, double totalAmount, String paymentStatus) {
        this.saleId = saleId;
        this.customerId = customerId;
        this.userId = userId;
        this.quotationId = quotationId;
        this.saleDate = saleDate;
        this.discount = discount;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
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

    public Integer getQuotationId() {
        return quotationId;
    }

    public void setQuotationId(Integer quotationId) {
        this.quotationId = quotationId;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Sale{" + "saleId=" + saleId + ", customerId=" + customerId + ", userId=" + userId + ", quotationId=" + quotationId + ", saleDate=" + saleDate + ", discount=" + discount + ", totalAmount=" + totalAmount + ", paymentStatus=" + paymentStatus + '}';
    }
    
    
}
