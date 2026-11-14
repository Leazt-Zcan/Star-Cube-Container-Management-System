package lk.ijse.containermanagementsystem.model;

import java.time.LocalDate;

public class CustomerPayment {
    private int paymentId;
    private int saleId;
    private int userId;
    private double amount;
    private String paymentMethod;
    private LocalDate paymentDate;
    private String referenceNo;

    public CustomerPayment() {
    }

    public CustomerPayment(int paymentId, int saleId, int userId, double amount, String paymentMethod, LocalDate paymentDate, String referenceNo) {
        this.paymentId = paymentId;
        this.saleId = saleId;
        this.userId = userId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.referenceNo = referenceNo;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    @Override
    public String toString() {
        return "CustomerPayment{" + "paymentId=" + paymentId + ", saleId=" + saleId + ", userId=" + userId + ", amount=" + amount + ", paymentMethod=" + paymentMethod + ", paymentDate=" + paymentDate + ", referenceNo=" + referenceNo + '}';
    }
    
    
}
