package lk.ijse.containermanagementsystem.model.table;

public class UserTbl {
    private String id;
    private String fullname;
    private String username;
    private String role;
    private String status;

    public UserTbl() {
    }

    public UserTbl(String id, String fullname, String username, String role, String status) {
        this.id = id;
        this.fullname = fullname;
        this.username = username;
        this.role = role;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "UserTbl{" + "id=" + id + ", fullname=" + fullname + ", username=" + username + ", role=" + role + ", status=" + status + '}';
    }
    
    
}
