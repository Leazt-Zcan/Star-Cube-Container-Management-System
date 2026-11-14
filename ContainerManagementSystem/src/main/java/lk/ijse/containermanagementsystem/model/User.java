package lk.ijse.containermanagementsystem.model;

public class User {
    private int userId;
    private int roleId;
    private String fullName;
    private String username;
    private String passwordHash;
    private String email;
    private String phone;
    private String status;

    public User() {
    }

    public User(int userId, int roleId, String fullName, String username, String passwordHash, String email, String phone, String status) {
        this.userId = userId;
        this.roleId = roleId;
        this.fullName = fullName;
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.phone = phone;
        this.status = status;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "User{" + "userId=" + userId + ", roleId=" + roleId + ", fullName=" + fullName + ", username=" + username + ", passwordHash=" + passwordHash + ", email=" + email + ", phone=" + phone + ", status=" + status + '}';
    }
    
    
}
