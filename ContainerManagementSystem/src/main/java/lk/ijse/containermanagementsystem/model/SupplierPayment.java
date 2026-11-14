package lk.ijse.containermanagementsystem.model;

import java.time.LocalDate;

public class SupplierPayment {
    private int supplierPaymentId;
    private int poId;
    private int userId;
    private double amount;
    private String paymentMethod;
    private LocalDate paymentDate;
    private String referenceNo;

    public SupplierPayment() {
    }

    public SupplierPayment(int supplierPaymentId, int poId, int userId, double amount, String paymentMethod, LocalDate paymentDate, String referenceNo) {
        this.supplierPaymentId = supplierPaymentId;
        this.poId = poId;
        this.userId = userId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.referenceNo = referenceNo;
    }

    public int getSupplierPaymentId() {
        return supplierPaymentId;
    }

    public void setSupplierPaymentId(int supplierPaymentId) {
        this.supplierPaymentId = supplierPaymentId;
    }

    public int getPoId() {
        return poId;
    }

    public void setPoId(int poId) {
        this.poId = poId;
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
        return "SupplierPayment{" + "supplierPaymentId=" + supplierPaymentId + ", poId=" + poId + ", userId=" + userId + ", amount=" + amount + ", paymentMethod=" + paymentMethod + ", paymentDate=" + paymentDate + ", referenceNo=" + referenceNo + '}';
    }
    
    
}
