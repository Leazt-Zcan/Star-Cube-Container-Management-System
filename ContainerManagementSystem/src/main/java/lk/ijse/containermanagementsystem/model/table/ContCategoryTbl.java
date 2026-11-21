package lk.ijse.containermanagementsystem.model.table;

public class ContCategoryTbl {
    private String id;
    private String name;
    private String size;
    private String type;
    private String description;

    public ContCategoryTbl() {
    }

    public ContCategoryTbl(String id, String name, String size, String type, String description) {
        this.id = id;
        this.name = name;
        this.size = size;
        this.type = type;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "ContCategoryTbl{" + "id=" + id + ", name=" + name + ", size=" + size + ", type=" + type + ", description=" + description + '}';
    }
    
    
}
