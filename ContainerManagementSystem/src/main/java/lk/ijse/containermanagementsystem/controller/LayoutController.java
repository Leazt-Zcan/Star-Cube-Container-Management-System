package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;

public class LayoutController implements Initializable{

    @FXML
    private Button navBtnLogout;

    @FXML
    void clickNavBtnLogout(ActionEvent event) throws IOException {
        ContainerManagementSystem.getScene().setRoot(ContainerManagementSystem.fxmlLoader("Login"));
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    
    }
    
}
