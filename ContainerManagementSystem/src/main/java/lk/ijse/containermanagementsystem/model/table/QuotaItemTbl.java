package lk.ijse.containermanagementsystem.model.table;

public class QuotaItemTbl {
    private int no;
    private int id;
    private String contNo;
    private String category;
    private String price;

    public QuotaItemTbl() {
    }

    public QuotaItemTbl(int no, int id, String contNo, String category, String price) {
        this.no = no;
        this.id = id;
        this.contNo = contNo;
        this.category = category;
        this.price = price;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContNo() {
        return contNo;
    }

    public void setContNo(String contNo) {
        this.contNo = contNo;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "QuotaItemTbl{" + "no=" + no + ", id=" + id + ", contNo=" + contNo + ", category=" + category + ", price=" + price + '}';
    }
    
    
}
