package lk.ijse.containermanagementsystem.model;

public class YardLocation {
    private int locationId;
    private String yardZone;
    private String blockCode;
    private int slotNo;
    private int capacity;
    private String status;

    public YardLocation() {
    }

    public YardLocation(int locationId, String yardZone, String blockCode, int slotNo, int capacity, String status) {
        this.locationId = locationId;
        this.yardZone = yardZone;
        this.blockCode = blockCode;
        this.slotNo = slotNo;
        this.capacity = capacity;
        this.status = status;
    }

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    public String getYardZone() {
        return yardZone;
    }

    public void setYardZone(String yardZone) {
        this.yardZone = yardZone;
    }

    public String getBlockCode() {
        return blockCode;
    }

    public void setBlockCode(String blockCode) {
        this.blockCode = blockCode;
    }

    public int getSlotNo() {
        return slotNo;
    }

    public void setSlotNo(int slotNo) {
        this.slotNo = slotNo;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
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
        return "YardLocation{" + "locationId=" + locationId + ", yardZone=" + yardZone + ", blockCode=" + blockCode + ", slotNo=" + slotNo + ", capacity=" + capacity + ", status=" + status + '}';
    }
    
    
}
