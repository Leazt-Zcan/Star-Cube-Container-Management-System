package lk.ijse.containermanagementsystem.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController implements Initializable{

    @FXML
    private Button btnLogin;

    @FXML
    private PasswordField inputTextPass;

    @FXML
    private TextField inputTextUser;

    @FXML
    void clickBtnLogin(ActionEvent event) {

    }

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    
    }
    
}
