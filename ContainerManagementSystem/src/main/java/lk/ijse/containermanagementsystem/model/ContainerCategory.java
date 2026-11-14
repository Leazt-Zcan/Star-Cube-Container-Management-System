package lk.ijse.containermanagementsystem.model;

public class ContainerCategory {
    private int categoryId;
    private String categoryName;
    private int sizeFt;
    private String containerType;
    private String description;

    public ContainerCategory() {
    }

    public ContainerCategory(int categoryId, String categoryName, int sizeFt, String containerType, String description) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.sizeFt = sizeFt;
        this.containerType = containerType;
        this.description = description;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getSizeFt() {
        return sizeFt;
    }

    public void setSizeFt(int sizeFt) {
        this.sizeFt = sizeFt;
    }

    public String getContainerType() {
        return containerType;
    }

    public void setContainerType(String containerType) {
        this.containerType = containerType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "ContainerCategory{" + "categoryId=" + categoryId + ", categoryName=" + categoryName + ", sizeFt=" + sizeFt + ", containerType=" + containerType + ", description=" + description + '}';
    }
    
    
}
