package lk.ijse.containermanagementsystem.model.table;

public class OrderLinesTbl {
    private String category;
    private String condition;
    private int qty;
    private double unitCost;
    private double lineTotal;

    public OrderLinesTbl() {
    }

    public OrderLinesTbl(String category, String condition, int qty, double unitCost, double lineTotal) {
        this.category = category;
        this.condition = condition;
        this.qty = qty;
        this.unitCost = unitCost;
        this.lineTotal = lineTotal;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(double unitCost) {
        this.unitCost = unitCost;
    }

    public double getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(double lineTotal) {
        this.lineTotal = lineTotal;
    }

    @Override
    public String toString() {
        return "OrderLinesTbl{" + "category=" + category + ", condition=" + condition + ", qty=" + qty + ", unitCost=" + unitCost + ", lineTotal=" + lineTotal + '}';
    }

    
    
}
