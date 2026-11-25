package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.controller.helper.PasswordHash;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.User;

public class LoginController implements Initializable{
    
    Connection conn;
    
    public static User loginUser = null;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    
    }
    
    @FXML
    private Button btnLogin;

    @FXML
    private PasswordField inputTextPass;

    @FXML
    private TextField inputTextUser;

    @FXML
    private Button powerBtn;
    
    @FXML
    private Label errorLabel;

    
    @FXML
    void clickBtnLogin(ActionEvent event) throws IOException{
        String inputUsername = inputTextUser.getText().trim();
        String inputPassword = inputTextPass.getText().trim();
        
        login(inputUsername, inputPassword);
    }
    
    private void login(String inputUsername, String inputPassword) throws IOException{
        if(inputUsername.isEmpty() || inputPassword.isEmpty()){
            errorLabel.setText("* Invalid Username or Password.");
            return;
        }
        
        List<User> userList = getAllUsers();
        
        for (User user : userList) {
            if(inputUsername.equals(user.getUsername())){
                if(PasswordHash.passwordVerifyer(inputPassword, user.getPasswordHash())){
                    loginUser = user;
                    ContainerManagementSystem.getScene().setRoot(ContainerManagementSystem.fxmlLoader("Layout"));         
                    break;
                } else {
                    errorLabel.setText("* Invalid Username or Password.");
                }
            } else {
                errorLabel.setText("* Invalid Username or Password.");
            }
        }
        
    }
    
    private List<User> getAllUsers(){
        List<User> userList = new ArrayList<>();

        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM users WHERE status='Active'";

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
    
    @FXML
    void clickBtnPower(ActionEvent event) throws IOException{
        System.exit(0);
    }    
}
