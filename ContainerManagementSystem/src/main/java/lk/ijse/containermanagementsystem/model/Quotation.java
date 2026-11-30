package lk.ijse.containermanagementsystem.model;

import java.time.LocalDate;
import java.util.List;

public class Quotation {
    private int quotationId;
    private String qNo;
    private int customerId;
    private int userId;
    private LocalDate quotationDate;
    private LocalDate validUntil;
    private String status;
    private double totalAmount;
    private List<QuotationItem> quotationItemList;

    public Quotation() {
    }

    public Quotation(int quotationId, String qNo, int customerId, int userId, LocalDate quotationDate, LocalDate validUntil, String status, double totalAmount) {
        this.quotationId = quotationId;
        this.qNo = qNo;
        this.customerId = customerId;
        this.userId = userId;
        this.quotationDate = quotationDate;
        this.validUntil = validUntil;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public List<QuotationItem> getQuotationItemList() {
        return quotationItemList;
    }

    public void setQuotationItemList(List<QuotationItem> quotationItemList) {
        this.quotationItemList = quotationItemList;
    }

    
    
    public int getQuotationId() {
        return quotationId;
    }

    public void setQuotationId(int quotationId) {
        this.quotationId = quotationId;
    }

    public String getqNo() {
        return qNo;
    }

    public void setqNo(String qNo) {
        this.qNo = qNo;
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
        return "Quotation{" + "quotationId=" + quotationId + ", qNo=" + qNo + ", customerId=" + customerId + ", userId=" + userId + ", quotationDate=" + quotationDate + ", validUntil=" + validUntil + ", status=" + status + ", totalAmount=" + totalAmount + '}';
    }

    
}
