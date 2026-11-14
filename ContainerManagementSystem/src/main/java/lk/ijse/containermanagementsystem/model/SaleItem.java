package lk.ijse.containermanagementsystem.model;

public class SaleItem {
    private int saleItemId;
    private int saleId;
    private int containerId;
    private double unitPrice;

    public SaleItem() {
    }

    public SaleItem(int saleItemId, int saleId, int containerId, double unitPrice) {
        this.saleItemId = saleItemId;
        this.saleId = saleId;
        this.containerId = containerId;
        this.unitPrice = unitPrice;
    }

    public int getSaleItemId() {
        return saleItemId;
    }

    public void setSaleItemId(int saleItemId) {
        this.saleItemId = saleItemId;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getContainerId() {
        return containerId;
    }

    public void setContainerId(int containerId) {
        this.containerId = containerId;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return "SaleItem{" + "saleItemId=" + saleItemId + ", saleId=" + saleId + ", containerId=" + containerId + ", unitPrice=" + unitPrice + '}';
    }
    
    
}
