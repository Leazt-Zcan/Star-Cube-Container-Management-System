package lk.ijse.containermanagementsystem.model;

import java.time.LocalDateTime;

public class StockMovement {
    private int movementId;
    private int containerId;
    private int fromLocationId;
    private int toLocationId;
    private int userId;
    private String movementType;
    private LocalDateTime movedAt;

    public StockMovement() {
    }

    public StockMovement(int movementId, int containerId, int fromLocationId, int toLocationId, int userId, String movementType, LocalDateTime movedAt) {
        this.movementId = movementId;
        this.containerId = containerId;
        this.fromLocationId = fromLocationId;
        this.toLocationId = toLocationId;
        this.userId = userId;
        this.movementType = movementType;
        this.movedAt = movedAt;
    }

    public int getMovementId() {
        return movementId;
    }

    public void setMovementId(int movementId) {
        this.movementId = movementId;
    }

    public int getContainerId() {
        return containerId;
    }

    public void setContainerId(int containerId) {
        this.containerId = containerId;
    }

    public int getFromLocationId() {
        return fromLocationId;
    }

    public void setFromLocationId(int fromLocationId) {
        this.fromLocationId = fromLocationId;
    }

    public int getToLocationId() {
        return toLocationId;
    }

    public void setToLocationId(int toLocationId) {
        this.toLocationId = toLocationId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public LocalDateTime getMovedAt() {
        return movedAt;
    }

    public void setMovedAt(LocalDateTime movedAt) {
        this.movedAt = movedAt;
    }

    @Override
    public String toString() {
        return "StockMovement{" + "movementId=" + movementId + ", containerId=" + containerId + ", fromLocationId=" + fromLocationId + ", toLocationId=" + toLocationId + ", userId=" + userId + ", movementType=" + movementType + ", movedAt=" + movedAt + '}';
    }
    
    
}
