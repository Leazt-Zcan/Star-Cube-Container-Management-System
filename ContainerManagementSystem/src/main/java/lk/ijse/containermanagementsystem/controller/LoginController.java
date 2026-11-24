package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.model.User;

public class LoginController implements Initializable{

    public static User loggedUser = null;
    
    public static User getUser(){
        return loggedUser;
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
    void clickBtnLogin(ActionEvent event) throws IOException{
        ContainerManagementSystem.getScene().setRoot(ContainerManagementSystem.fxmlLoader("Layout")); 
        
    }
    
    @FXML
    void clickBtnPower(ActionEvent event) throws IOException{
        System.exit(0);
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    
    }
    
}
