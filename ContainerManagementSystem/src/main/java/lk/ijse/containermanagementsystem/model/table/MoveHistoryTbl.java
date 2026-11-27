package lk.ijse.containermanagementsystem.model.table;

public class MoveHistoryTbl {
    private String dateTime; 
    private String containerNo; 
    private String movement; 
    private String from; 
    private String to; 
    private String by;

    public MoveHistoryTbl() {
    }

    public MoveHistoryTbl(String dateTime, String containerNo, String movement, String from, String to, String by) {
        this.dateTime = dateTime;
        this.containerNo = containerNo;
        this.movement = movement;
        this.from = from;
        this.to = to;
        this.by = by;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getContainerNo() {
        return containerNo;
    }

    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public String getMovement() {
        return movement;
    }

    public void setMovement(String movement) {
        this.movement = movement;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getBy() {
        return by;
    }

    public void setBy(String by) {
        this.by = by;
    }

    @Override
    public String toString() {
        return "MoveHistoryTbl{" + "dateTime=" + dateTime + ", containerNo=" + containerNo + ", movement=" + movement + ", from=" + from + ", to=" + to + ", by=" + by + '}';
    }
    
    
}
