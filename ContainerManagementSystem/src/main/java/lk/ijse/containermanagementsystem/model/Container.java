package lk.ijse.containermanagementsystem.model;

public class Container {
    private int containerId;
    private String containerNo;
    private int categoryId;
    private Integer locationId;
    private Integer poId;
    private String conditionGrade;
    private String status;
    private double purchaseCost;
    private double sellingPrice;
    
    public Container() {
    }

    public Container(int containerId, String containerNo, int categoryId, Integer locationId, Integer poId, String conditionGrade, String status, double purchaseCost, double sellingPrice) {
        this.containerId = containerId;
        this.containerNo = containerNo;
        this.categoryId = categoryId;
        this.locationId = locationId;
        this.poId = poId;
        this.conditionGrade = conditionGrade;
        this.status = status;
        this.purchaseCost = purchaseCost;
        this.sellingPrice = sellingPrice;
    }

    public int getContainerId() {
        return containerId;
    }

    public void setContainerId(int containerId) {
        this.containerId = containerId;
    }

    public String getContainerNo() {
        return containerNo;
    }

    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public Integer getLocationId() {
        return locationId;
    }

    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }

    public Integer getPoId() {
        return poId;
    }

    public void setPoId(Integer poId) {
        this.poId = poId;
    }

    public String getConditionGrade() {
        return conditionGrade;
    }

    public void setConditionGrade(String conditionGrade) {
        this.conditionGrade = conditionGrade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPurchaseCost() {
        return purchaseCost;
    }

    public void setPurchaseCost(double purchaseCost) {
        this.purchaseCost = purchaseCost;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    @Override
    public String toString() {
        return "Container{" + "containerId=" + containerId + ", containerNo=" + containerNo + ", categoryId=" + categoryId + ", locationId=" + locationId + ", poId=" + poId + ", conditionGrade=" + conditionGrade + ", status=" + status + ", purchaseCost=" + purchaseCost + ", sellingPrice=" + sellingPrice + '}';
    }
    
    
}
