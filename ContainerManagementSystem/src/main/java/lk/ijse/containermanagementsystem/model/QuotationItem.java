package lk.ijse.containermanagementsystem.model;

public class QuotationItem {
    private int quotationItemId;
    private int quotationId;
    private int containerId;
    private double unitPrice;

    public QuotationItem() {
    }

    public QuotationItem(int quotationItemId, int quotationId, int containerId, double unitPrice) {
        this.quotationItemId = quotationItemId;
        this.quotationId = quotationId;
        this.containerId = containerId;
        this.unitPrice = unitPrice;
    }

    public int getQuotationItemId() {
        return quotationItemId;
    }

    public void setQuotationItemId(int quotationItemId) {
        this.quotationItemId = quotationItemId;
    }

    public int getQuotationId() {
        return quotationId;
    }

    public void setQuotationId(int quotationId) {
        this.quotationId = quotationId;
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
        return "QuotationItem{" + "quotationItemId=" + quotationItemId + ", quotationId=" + quotationId + ", containerId=" + containerId + ", unitPrice=" + unitPrice + '}';
    }
    
    
}
