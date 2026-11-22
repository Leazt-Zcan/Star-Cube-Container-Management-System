package lk.ijse.containermanagementsystem.model.table;

public class LocationTbl {
    private String id;
    private String blockCode;
    private String zone;
    private String slot;
    private String capacity;
    private String status;

    public LocationTbl() {
    }

    public LocationTbl(String id, String blockCode, String zone, String slot, String capacity, String status) {
        this.id = id;
        this.blockCode = blockCode;
        this.zone = zone;
        this.slot = slot;
        this.capacity = capacity;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBlockCode() {
        return blockCode;
    }

    public void setBlockCode(String blockCode) {
        this.blockCode = blockCode;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public String getSlot() {
        return slot;
    }

    public void setSlot(String slot) {
        this.slot = slot;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "LocationTbl{" + "id=" + id + ", blockCode=" + blockCode + ", zone=" + zone + ", slot=" + slot + ", capacity=" + capacity + ", status=" + status + '}';
    }
    
    
}
