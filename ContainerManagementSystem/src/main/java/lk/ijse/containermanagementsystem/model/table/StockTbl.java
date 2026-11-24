package lk.ijse.containermanagementsystem.model.table;

public class StockTbl {
    private String id;
    private String category;
    private String condition;
    private int qty;
    private int reOrder;
    private String alert;

    public StockTbl() {
    }

    public StockTbl(String id, String category, String condition, int qty, int reOrder, String alert) {
        this.id = id;
        this.category = category;
        this.condition = condition;
        this.qty = qty;
        this.reOrder = reOrder;
        this.alert = alert;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public int getReOrder() {
        return reOrder;
    }

    public void setReOrder(int reOrder) {
        this.reOrder = reOrder;
    }

    public String getAlert() {
        return alert;
    }

    public void setAlert(String alert) {
        this.alert = alert;
    }

    @Override
    public String toString() {
        return "stockTbl{" + "id=" + id + ", category=" + category + ", condition=" + condition + ", qty=" + qty + ", reOrder=" + reOrder + ", alert=" + alert + '}';
    }
    
    
}
