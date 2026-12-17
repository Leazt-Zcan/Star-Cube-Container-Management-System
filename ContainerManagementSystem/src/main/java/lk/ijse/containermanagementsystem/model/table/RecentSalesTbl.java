package lk.ijse.containermanagementsystem.model.table;

public class RecentSalesTbl {
    private String invoice;
    private String customer;
    private String amount;
    private String status;

    public RecentSalesTbl() {
    }

    public RecentSalesTbl(String invoice, String customer, String amount, String status) {
        this.invoice = invoice;
        this.customer = customer;
        this.amount = amount;
        this.status = status;
    }

    public String getInvoice() {
        return invoice;
    }

    public void setInvoice(String invoice) {
        this.invoice = invoice;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "RecentSalesTbl{" + "invoice=" + invoice + ", customer=" + customer + ", amount=" + amount + ", status=" + status + '}';
    }

    
}
