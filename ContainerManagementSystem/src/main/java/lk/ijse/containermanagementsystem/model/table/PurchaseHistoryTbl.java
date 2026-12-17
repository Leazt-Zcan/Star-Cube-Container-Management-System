package lk.ijse.containermanagementsystem.model.table;

public class PurchaseHistoryTbl {
    private String poNo;
    private String date;
    private String status;
    private String total;
    private String paid;

    public PurchaseHistoryTbl() {
    }

    public PurchaseHistoryTbl(String poNo, String date, String status, String total, String paid) {
        this.poNo = poNo;
        this.date = date;
        this.status = status;
        this.total = total;
        this.paid = paid;
    }

    public String getPoNo() {
        return poNo;
    }

    public void setPoNo(String poNo) {
        this.poNo = poNo;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    @Override
    public String toString() {
        return "PurchaseHistoryTbl{" + "poNo=" + poNo + ", date=" + date + ", status=" + status + ", total=" + total + ", paid=" + paid + '}';
    }
    
    
}
