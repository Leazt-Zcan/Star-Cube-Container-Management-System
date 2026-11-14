package lk.ijse.containermanagementsystem.model;

import java.time.LocalDateTime;

public class BackupLog {
    private int backupId;
    private int userId;
    private String filePath;
    private String status;
    private LocalDateTime backupDate;

    public BackupLog() {
    }

    public BackupLog(int backupId, int userId, String filePath, String status, LocalDateTime backupDate) {
        this.backupId = backupId;
        this.userId = userId;
        this.filePath = filePath;
        this.status = status;
        this.backupDate = backupDate;
    }

    public int getBackupId() {
        return backupId;
    }

    public void setBackupId(int backupId) {
        this.backupId = backupId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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

    public LocalDateTime getBackupDate() {
        return backupDate;
    }

    public void setBackupDate(LocalDateTime backupDate) {
        this.backupDate = backupDate;
    }

    @Override
    public String toString() {
        return "BackupLog{" + "backupId=" + backupId + ", userId=" + userId + ", filePath=" + filePath + ", status=" + status + ", backupDate=" + backupDate + '}';
    }
    
    
}
