package lk.ijse.containermanagementsystem.model;

public class PurchaseOrderItem {
    private int poItemId;
    private int poId;
    private int categoryId;
    private String conditionGrade;
    private int quantity;
    private double unitCost;

    public PurchaseOrderItem() {
    }

    public PurchaseOrderItem(int poItemId, int poId, int categoryId, String conditionGrade, int quantity, double unitCost) {
        this.poItemId = poItemId;
        this.poId = poId;
        this.categoryId = categoryId;
        this.conditionGrade = conditionGrade;
        this.quantity = quantity;
        this.unitCost = unitCost;
    }

    public int getPoItemId() {
        return poItemId;
    }

    public void setPoItemId(int poItemId) {
        this.poItemId = poItemId;
    }

    public int getPoId() {
        return poId;
    }

    public void setPoId(int poId) {
        this.poId = poId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getConditionGrade() {
        return conditionGrade;
    }

    public void setConditionGrade(String conditionGrade) {
        this.conditionGrade = conditionGrade;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(double unitCost) {
        this.unitCost = unitCost;
    }

    @Override
    public String toString() {
        return "PurchaseOrderItem{" + "poItemId=" + poItemId + ", poId=" + poId + ", categoryId=" + categoryId + ", conditionGrade=" + conditionGrade + ", quantity=" + quantity + ", unitCost=" + unitCost + '}';
    }
    
    
}
