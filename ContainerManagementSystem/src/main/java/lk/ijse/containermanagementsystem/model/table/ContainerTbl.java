package lk.ijse.containermanagementsystem.model.table;

public class ContainerTbl {
    private String id;
    private String containerNo;
    private String category;
    private String condition;
    private String location;
    private String status;
    private String price;

    public ContainerTbl() {
    }

    public ContainerTbl(String id, String containerNo, String category, String condition, String location, String status, String price) {
        this.id = id;
        this.containerNo = containerNo;
        this.category = category;
        this.condition = condition;
        this.location = location;
        this.status = status;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContainerNo() {
        return containerNo;
    }

    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "ContainerTbl{" + "id=" + id + ", containerNo=" + containerNo + ", category=" + category + ", condition=" + condition + ", location=" + location + ", status=" + status + ", price=" + price + '}';
    }
    
    
}
