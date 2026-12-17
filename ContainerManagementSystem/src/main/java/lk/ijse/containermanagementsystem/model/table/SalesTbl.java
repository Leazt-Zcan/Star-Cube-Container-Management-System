package lk.ijse.containermanagementsystem.model.table;

public class SalesTbl {
    private String id;
    private String invoiceNo;
    private String date;
    private String customer;
    private String total;
    private String paid;
    private String balance;
    private String status;

    public SalesTbl() {
    }

    public SalesTbl(String id, String invoiceNo, String date, String customer, String total, String paid, String balance, String status) {
        this.id = id;
        this.invoiceNo = invoiceNo;
        this.date = date;
        this.customer = customer;
        this.total = total;
        this.paid = paid;
        this.balance = balance;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getPaid() {
        return paid;
    }

    public void setPaid(String paid) {
        this.paid = paid;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "SalesTbl{" + "id=" + id + ", invoiceNo=" + invoiceNo + ", date=" + date + ", customer=" + customer + ", total=" + total + ", paid=" + paid + ", balance=" + balance + ", status=" + status + '}';
    }
    
    
}
