package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;

public class PurchaseController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    
    }
    
    @FXML
    private Button newPurchaseBtn;

    @FXML
    private AnchorPane subPane;

    @FXML
    void clickNewPurchaseBtn(ActionEvent event) throws IOException {
        loadFxml("NewPurchase");
    }
    
    private void loadFxml(String fxml) throws IOException {
        Parent parent = ContainerManagementSystem.fxmlLoader(fxml);
        setAnchorAlignment(parent);
        subPane.getChildren().setAll(parent);
    }

    private void setAnchorAlignment(Parent fxml) {
        AnchorPane.setTopAnchor(fxml, 0.0);
        AnchorPane.setBottomAnchor(fxml, 0.0);
        AnchorPane.setRightAnchor(fxml, 0.0);
        AnchorPane.setLeftAnchor(fxml, 0.0);
    }
}
