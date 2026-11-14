package lk.ijse.containermanagementsystem.model;

public class InventoryStock {
    private int stockId;
    private int categoryId;
    private String conditionGrade;
    private int qtyOnHand;
    private int reorderLevel;

    public InventoryStock() {
    }

    public InventoryStock(int stockId, int categoryId, String conditionGrade, int qtyOnHand, int reorderLevel) {
        this.stockId = stockId;
        this.categoryId = categoryId;
        this.conditionGrade = conditionGrade;
        this.qtyOnHand = qtyOnHand;
        this.reorderLevel = reorderLevel;
    }

    public int getStockId() {
        return stockId;
    }

    public void setStockId(int stockId) {
        this.stockId = stockId;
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

    public int getQtyOnHand() {
        return qtyOnHand;
    }

    public void setQtyOnHand(int qtyOnHand) {
        this.qtyOnHand = qtyOnHand;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    @Override
    public String toString() {
        return "InventoryStock{" + "stockId=" + stockId + ", categoryId=" + categoryId + ", conditionGrade=" + conditionGrade + ", qtyOnHand=" + qtyOnHand + ", reorderLevel=" + reorderLevel + '}';
    }
    
    
}
