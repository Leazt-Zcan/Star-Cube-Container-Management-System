package lk.ijse.containermanagementsystem.model.table;

public class PurchaseTbl {
    private String poNo;
    private String supplier;
    private String date;
    private String status;
    private String total;
    private String paid;

    public PurchaseTbl() {
    }

    public PurchaseTbl(String poNo, String supplier, String date, String status, String total, String paid) {
        this.poNo = poNo;
        this.supplier = supplier;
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

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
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
        return "PurchaseTbl{" + "poNo=" + poNo + ", supplier=" + supplier + ", date=" + date + ", status=" + status + ", total=" + total + ", paid=" + paid + '}';
    }
    
    
}
