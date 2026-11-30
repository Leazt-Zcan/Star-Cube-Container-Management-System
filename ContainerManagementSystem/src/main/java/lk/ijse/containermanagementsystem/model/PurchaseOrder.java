package lk.ijse.containermanagementsystem.model;

import java.time.LocalDate;
import java.util.List;

public class PurchaseOrder {
    private int poId;
    private String poNo;
    private int supplierId;
    private int userId;
    private LocalDate orderDate;
    private String status;
    private double totalAmount;
    private List<PurchaseOrderItem> poItemList;

    public PurchaseOrder() {
    }

    public PurchaseOrder(int poId, String poNo, int supplierId, int userId, LocalDate orderDate, String status, double totalAmount) {
        this.poId = poId;
        this.poNo = poNo;
        this.supplierId = supplierId;
        this.userId = userId;
        this.orderDate = orderDate;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public List<PurchaseOrderItem> getPoItemList() {
        return poItemList;
    }

    public void setPoItemList(List<PurchaseOrderItem> poItemList) {
        this.poItemList = poItemList;
    }

    
    
    public String getPoNo() {
        return poNo;
    }

    public void setPoNo(String poNo) {
        this.poNo = poNo;
    }

    

    public int getPoId() {
        return poId;
    }

    public void setPoId(int poId) {
        this.poId = poId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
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
        return "PurchaseOrder{" + "poId=" + poId + ", poNo=" + poNo + ", supplierId=" + supplierId + ", userId=" + userId + ", orderDate=" + orderDate + ", status=" + status + ", totalAmount=" + totalAmount + '}';
    }

    
    
}
