package lk.ijse.containermanagementsystem.model.table;

public class BackupLogTbl {
    private String id;
    private String dateTime;
    private String username;
    private String filePath;
    private String status;

    public BackupLogTbl() {
    }

    public BackupLogTbl(String id, String dateTime, String username, String filePath, String status) {
        this.id = id;
        this.dateTime = dateTime;
        this.username = username;
        this.filePath = filePath;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "BackupLogTbl{" + "id=" + id + ", dateTime=" + dateTime + ", username=" + username + ", filePath=" + filePath + ", status=" + status + '}';
    }
    
    
}
