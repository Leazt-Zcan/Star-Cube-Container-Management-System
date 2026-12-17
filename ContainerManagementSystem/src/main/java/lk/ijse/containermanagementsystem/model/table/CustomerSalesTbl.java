package lk.ijse.containermanagementsystem.model.table;

public class CustomerSalesTbl {
    private String invoice;
    private String total;

    public CustomerSalesTbl() {
    }

    public CustomerSalesTbl(String invoice, String total) {
        this.invoice = invoice;
        this.total = total;
    }

    public String getInvoice() {
        return invoice;
    }

    public void setInvoice(String invoice) {
        this.invoice = invoice;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "CustomerSalesTbl{" + "invoice=" + invoice + ", total=" + total + '}';
    }
    
    
}
