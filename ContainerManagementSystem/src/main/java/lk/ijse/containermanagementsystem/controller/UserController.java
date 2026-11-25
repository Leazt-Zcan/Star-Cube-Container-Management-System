package lk.ijse.containermanagementsystem.controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.controller.helper.PasswordHash;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.Role;
import lk.ijse.containermanagementsystem.model.User;
import lk.ijse.containermanagementsystem.model.enums.UserStatus;
import lk.ijse.containermanagementsystem.model.table.UserTbl;

public class UserController implements Initializable {
    
    Connection conn;
    UserTbl selectedUserTbl = null;
    User selectedUser = null;
    
    private final String FULL_NAME_REGEX = "^[A-Za-z]+(?:\\s+[A-Za-z]+)*$";
    private final String USER_PHONE_REGEX = "^(?:(?:\\+94|0094|94)[\\s.-]?(?:0)?[1-9]\\d{8}|0(?:[1-9]\\d{8}))$";
    private final String USER_EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";    
    private final String USERNAME_REGEX = "^[a-z0-9._-]+$";
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("fullname"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        loadUserTable();
        //=========================

        colStatus.setCellFactory(col -> new TableCell<UserTbl, Void>() {

            Label labelActive = new Label("Active");

            {
                labelActive.setStyle(
                        "-fx-background-color: #143D2B;"
                        + "-fx-text-fill: #4ADE80;"
                        + "-fx-padding: 4px 12px;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-font-family:\"Google Sans\";"
                );
            }

            Label labelInactive = new Label("Inactive");

            {
                labelInactive.setStyle(
                        "-fx-background-color: #4A3F4A;"
                        + "-fx-text-fill: #D8C5D2;"
                        + "-fx-padding: 4px 12px;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-font-family:\"Google Sans\";"
                );
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                    return;
                }

                UserTbl user = getTableRow().getItem();

                if (user.getStatus().equals("Active")) {
                    setGraphic(labelActive);
                } else {
                    setGraphic(labelInactive);
                }

            }

        });


        
        String loginRole = getRoleName(LoginController.loginUser.getRoleId());
        if(!(loginRole.equals("Super Admin") || loginRole.equals("Administrator"))){
            userDetailsVbox.setVisible(false);
            userDetailsVbox.setDisable(true);
            usersVbox.setVisible(false);
            usersVbox.setDisable(true);
        }
        statusComboBox.getItems().addAll(UserStatus.values());
        loadRoleComboBox();
        
    }
    
    //========================= User Table ========================= 
    
    @FXML
    private TableView<UserTbl> userTable;
    
    @FXML
    private TableColumn<UserTbl, String> colFullName;

    @FXML
    private TableColumn<UserTbl, String> colId;

    @FXML
    private TableColumn<UserTbl, String> colRole;

    @FXML
    private TableColumn<UserTbl, Void> colStatus;

    @FXML
    private TableColumn<UserTbl, String> colUsername;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private PasswordField currentPasswordField;

    @FXML
    private Button deleteUserBtn;

    @FXML
    private TextField emailText;

    @FXML
    private TextField fullNameText;

    @FXML
    private PasswordField newPasswordField;

    @FXML
    private TextField phoneText;

    @FXML
    private ComboBox<Role> roleComboBox;

    @FXML
    private TextField searchNameText;

    @FXML
    private ComboBox<UserStatus> statusComboBox;

    @FXML
    private Button updateUserBtn;

    @FXML
    private VBox userDetailsVbox;

    @FXML
    private TextField userNameText;

    @FXML
    private VBox usersVbox;
    
    @FXML
    private Button addUserBtn;

    @FXML
    private Button changePasswordBtn;

    @FXML
    private Button clearBtn;

    //========================= Load Combo Boxes ========================= 
    
    public void loadRoleComboBox(){
        List<Role> roleList = new ArrayList<Role>();

        ObservableList<Role> roleObList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM roles ORDER BY role_id ASC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("role_id"));
                String name = result.getString("role_name");
                
                Role role = new Role(
                        id, name
                );
                
                roleList.add(role);
            }

            roleObList.addAll(roleList);

            roleComboBox.setItems(roleObList);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }
    
    //========================= Add User ========================= 
    
    public void addUser(User user) {

        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "INSERT INTO users("
                    + "role_id, "
                    + "full_name, "
                    + "username, "
                    + "password_hash, "
                    + "email, "
                    + "phone, "
                    + "status) "
                    + "VALUES(?,?,?,?,?,?,?)";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, user.getRoleId());
            pstmt.setString(2, user.getFullName());
            pstmt.setString(3, user.getUsername());
            pstmt.setString(4, user.getPasswordHash());
            pstmt.setString(5, user.getEmail());
            pstmt.setString(6, user.getPhone());
            pstmt.setString(7, user.getStatus());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "User Saved Successfully!");
                loadUserTable();
            } else {
                Notify.showErrorNotification("Error", "Something went wrong!");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }
    }
    
    
    @FXML
    void clickAddUserBtn(ActionEvent event) {
        String fullName = null;
        String username = null;
        String password = null;
        String email = null;
        String phone = null;
        int roleId = 0;
        String status = null;

        try {
            fullName = fullNameText.getText().trim();
            username = userNameText.getText().trim();
            password = username;
            email = emailText.getText().trim();
            phone = phoneText.getText().trim();

            roleId = roleComboBox.getSelectionModel().getSelectedItem().getRoleId();

            status = statusComboBox.getSelectionModel().getSelectedItem().getName();

        } catch (Exception e) {
            Notify.showErrorNotification("Error", "Please fill all fields!");
            return;
        }

        if (!fullName.matches(FULL_NAME_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid full name!");
        } else if (!username.matches(USERNAME_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid username!");
        } else if (roleId == 0) {
            Notify.showErrorNotification("Error", "Please select a role!");
        } else if (!email.matches(USER_EMAIL_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid email!");
        } else if (!phone.matches(USER_PHONE_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid phone number!");
        } else if (status == null) {
            Notify.showErrorNotification("Error", "Please select a status!");
        } else {

            String passwordHash = PasswordHash.passwordHasher(password);

            User userModel = new User(
                    0,
                    roleId,
                    fullName,
                    username,
                    passwordHash,
                    email,
                    phone,
                    status
            );

            addUser(userModel);
            cleanFields();
        }
    
    }
    
    //========================= Update User ========================= 
    
    public void updateUser(User user) {

        if (selectedUser == null) {
            Notify.showErrorNotification("Error", "Please select a user!");
            return;
        }

        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "UPDATE users SET "
                    + "full_name=?, "
                    + "username=?, "                    
                    + "email=?, "
                    + "phone=? "
                    + "WHERE user_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, user.getFullName());
            pstmt.setString(2, user.getUsername());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getPhone());
            pstmt.setInt(5, user.getUserId());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "User Updated Successfully!");

                selectedUser = null;

                loadUserTable();
            } else {
                Notify.showErrorNotification("Error", "Something went wrong!");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }
    }
    
    @FXML
    void clickUpdateUserBtn(ActionEvent event) {
        if (selectedUser == null) {
            Notify.showErrorNotification("Error", "Please select a user!");
            return;
        }

        String fullName = null;
        String username = null;
        String email = null;
        String phone = null;
        
        try {
            fullName = fullNameText.getText().trim();
            username = userNameText.getText().trim();
            email = emailText.getText().trim();
            phone = phoneText.getText().trim();

        } catch (Exception e) {
            Notify.showErrorNotification("Error", "Please fill all fields!");
            return;
        }

        if (!fullName.matches(FULL_NAME_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid full name!");
        } else if (!username.matches(USERNAME_REGEX)) {
            Notify.showErrorNotification("Error", "Please enter username!");
        } else if (!email.matches(USER_EMAIL_REGEX)) {
            Notify.showErrorNotification("Error", "Please enter email!");
        } else if (!phone.matches(USER_PHONE_REGEX)) {
            Notify.showErrorNotification("Error", "Please enter phone number!");
        } else {

            
            User userModel = new User(
                    selectedUser.getUserId(),
                    0,
                    fullName,
                    username,
                    null,
                    email,
                    phone,
                    null
            );

            updateUser(userModel);
            cleanFields();
        }
    }

    //========================= Delete User ========================= 
    
    public void deleteUser() {

        if (selectedUser == null) {
            Notify.showErrorNotification("Error", "Please select a user!");
            return;
        }
        String msg = null;
        String status = null;
        
        if(selectedUser.getStatus().equals(UserStatus.ACTIVE.getName())){
            status = UserStatus.INACTIVE.getName();
            msg = "User de-activated successfully!";
        }else if(selectedUser.getStatus().equals(UserStatus.INACTIVE.getName())){
            status = UserStatus.ACTIVE.getName();
            msg = "User re-activated successfully!";
        }
        
        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "UPDATE users set "
                    + "status=? "
                    + "WHERE user_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, status);
            pstmt.setInt(2, selectedUser.getUserId());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", msg);

                selectedUser = null;

                loadUserTable();
            } else {
                Notify.showErrorNotification("Error", "Something went wrong!");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }
    }
    
    @FXML
    void clickDeleteUserBtn(ActionEvent event) {
        
        if (selectedUser == null) {
            Notify.showErrorNotification("Error", "Please select a user!");
            return;
        }

        deleteUser();
        cleanFields();
    }

    //========================= Search User ========================= 
    
    public void searchUser() throws SQLException {
        
        List<User> userList = new ArrayList<User>();
        String search = searchNameText.getText();
        conn = DBConnection.getInstance().getConnection();

        String query = "SELECT * FROM users "
                + "WHERE full_name LIKE ? "
                + "OR username LIKE ?";

        PreparedStatement pstmt = conn.prepareStatement(query);

        pstmt.setString(1, "%" + search + "%");
        pstmt.setString(2, "%" + search + "%");

        ResultSet result = pstmt.executeQuery();

        while (result.next()) {

            User user = new User(
                    result.getInt("user_id"),
                    result.getInt("role_id"),
                    result.getString("full_name"),
                    result.getString("username"),
                    result.getString("password_hash"),
                    result.getString("email"),
                    result.getString("phone"),
                    result.getString("status")
            );

            userList.add(user);
        }
        loadSpecificUserTable(userList);
        pstmt.close();

    }
    
    @FXML
    void typeSearchName(KeyEvent event) throws SQLException {
        searchUser();
    }

    //========================= Load User Table ========================= 
    
    private void loadSpecificUserTable(List<User> userList) {

        List<UserTbl> userTblList = new ArrayList<UserTbl>();

        for (User u : userList) {
            UserTbl locTbl = new UserTbl(
                    String.valueOf(u.getUserId()),
                    u.getFullName(),
                    u.getUsername(),
                    getRoleName(u.getRoleId()),
                    u.getStatus()
            );
            userTblList.add(locTbl);
        }

        ObservableList<UserTbl> obList = FXCollections.observableArrayList(userTblList);
        userTable.setItems(obList);
    }
    
    private void loadUserTable() {
        List<User> userList = getAllUsers();

        List<UserTbl> userTblList = new ArrayList<UserTbl>();

        for (User u : userList) {
            UserTbl locTbl = new UserTbl(
                    String.valueOf(u.getUserId()),
                    u.getFullName(),
                    u.getUsername(),
                    getRoleName(u.getRoleId()),
                    u.getStatus()
            );
            userTblList.add(locTbl);
        }

        ObservableList<UserTbl> obList = FXCollections.observableArrayList(userTblList);
        userTable.setItems(obList);
    }
    
    private List<User> getAllUsers(){
        List<User> userList = new ArrayList<>();

        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM users";

            Statement stmt = conn.createStatement();
            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int userId = result.getInt("user_id");
                int roleId = result.getInt("role_id");
                String fullName = result.getString("full_name");
                String userName = result.getString("username");
                String userPassword = result.getString("password_hash");
                String email = result.getString("email");
                String phone = result.getString("phone");
                String status = result.getString("status");

                User user = new User(
                        userId,
                        roleId,
                        fullName,
                        userName,
                        userPassword,
                        email,
                        phone,
                        status
                );

                userList.add(user);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return userList;
    }
    
    public String getRoleName(int id){
        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT role_name FROM roles "
                    + "WHERE role_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, id);

            ResultSet result = pstmt.executeQuery();

            String roleName = null;
            while (result.next()) {
                roleName = result.getString("role_name");
            }

            pstmt.close();
            return roleName;

        } catch (SQLException e) {
            return null;
        }
    }

    @FXML
    void clickGetUserInfo(MouseEvent event) {
        selectedUserTbl = userTable.getSelectionModel().getSelectedItem();

        try{
            selectedUser = getUserById(Integer.parseInt(selectedUserTbl.getId()));
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
            return;
        }
        
        fullNameText.setText(selectedUser.getFullName());
        userNameText.setText(selectedUser.getUsername());
        emailText.setText(selectedUser.getEmail());
        phoneText.setText(selectedUser.getPhone());
        
        for (UserStatus status : UserStatus.values()) {
            if(selectedUser.getStatus().equals(status.getName())){
                statusComboBox.getSelectionModel().select(status);
                break;
            }
        }
        
        for (Role role : roleComboBox.getItems()) {
            if(selectedUser.getRoleId() == role.getRoleId()){
                roleComboBox.getSelectionModel().select(role);
                break;
            }
        }
        
        statusComboBox.setDisable(true);
        roleComboBox.setDisable(true);
    }
    
    public User getUserById(int id) throws SQLException {

        conn = DBConnection.getInstance().getConnection();

        String query = "SELECT * FROM users WHERE user_id=?";

        PreparedStatement pstmt = conn.prepareStatement(query);

        pstmt.setInt(1, id);

        ResultSet result = pstmt.executeQuery();

        User user = null;

        if (result.next()) {

            user = new User(
                    result.getInt("user_id"),
                    result.getInt("role_id"),
                    result.getString("full_name"),
                    result.getString("username"),
                    result.getString("password_hash"),
                    result.getString("email"),
                    result.getString("phone"),
                    result.getString("status")
            );

        }

        result.close();
        pstmt.close();

        return user;
    }

    @FXML
    void clickClearBtn(ActionEvent event) {
        cleanFields();
    }
    
    public void cleanFields() {
        selectedUser = null;
        selectedUserTbl = null;
        fullNameText.setText("");
        userNameText.setText("");
        emailText.setText("");
        phoneText.setText("");
        statusComboBox.getSelectionModel().clearSelection();
        roleComboBox.getSelectionModel().clearSelection();
        currentPasswordField.setText("");
        newPasswordField.setText("");
        confirmPasswordField.setText("");
        
        statusComboBox.setDisable(false);
        roleComboBox.setDisable(false);
        
    }
    
    //========================= Change Password ========================= 
    
    public void checkPassword(){
        String currentPassword = currentPasswordField.getText().trim();
        String newPassword = newPasswordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();
        int id = LoginController.loginUser.getUserId();
        
        if(currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()){
            Notify.showErrorNotification("Error", "All fields are required!");
            cleanFields();
            return;
        }
        
        if(PasswordHash.passwordVerifyer(currentPassword, LoginController.loginUser.getPasswordHash())){
            
            if(newPassword.equals(confirmPassword)){
                
                String newHash = PasswordHash.passwordHasher(newPassword);
                
                changePassword(id, newHash);
                cleanFields();
                
            } else {
                Notify.showErrorNotification("Error", "Could not confirm new password!");
                cleanFields();
            }
            
        } else {
            Notify.showErrorNotification("Error", "Incorrect password!");
            cleanFields();
        }
    }
    
    public void changePassword(int id, String newHash){
        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "UPDATE users SET "
                    + "password_hash=? "
                    + "WHERE user_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, newHash);
            pstmt.setInt(2, id);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "Password changed successfully!");
            } else {
                Notify.showErrorNotification("Error", "Something went wrong!");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }
    }
    
    @FXML
    void clickChangePasswordBtn(ActionEvent event) {
        checkPassword();
    }
    
}
