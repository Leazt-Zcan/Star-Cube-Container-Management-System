package lk.ijse.containermanagementsystem.model.table;

public class QuotationTbl {
    private String quotaNo;
    private String customer;
    private String date;
    private String validDate;
    private String status;
    private String amount;

    public QuotationTbl() {
    }

    public QuotationTbl(String qNo, String customer, String date, String validDate, String status, String amount) {
        this.quotaNo = qNo;
        this.customer = customer;
        this.date = date;
        this.validDate = validDate;
        this.status = status;
        this.amount = amount;
    }

    public String getQuotaNo() {
        return quotaNo;
    }

    public void setQuotaNo(String qNo) {
        this.quotaNo = qNo;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getValidDate() {
        return validDate;
    }

    public void setValidDate(String validDate) {
        this.validDate = validDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "QuotationTbl{" + "qNo=" + quotaNo + ", customer=" + customer + ", date=" + date + ", validDate=" + validDate + ", status=" + status + ", amount=" + amount + '}';
    }
    
    
    
}
