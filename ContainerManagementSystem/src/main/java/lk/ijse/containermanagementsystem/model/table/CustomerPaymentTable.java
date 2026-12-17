package lk.ijse.containermanagementsystem.model.table;

public class CustomerPaymentTable {
    private String date;
    private String amount;

    public CustomerPaymentTable() {
    }

    public CustomerPaymentTable(String date, String amount) {
        this.date = date;
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "CustomerPaymentTable{" + "date=" + date + ", amount=" + amount + '}';
    }
    
    
}
