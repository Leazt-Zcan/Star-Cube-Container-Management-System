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
import javafx.scene.text.Text;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;

public class LayoutController implements Initializable{

    @FXML
    private AnchorPane mainPane;
    
    @FXML
    private Text currentWindowText;

    @FXML
    private Button navBtnBackup;

    @FXML
    private Button navBtnContCategory;

    @FXML
    private Button navBtnContainer;

    @FXML
    private Button navBtnCustomer;

    @FXML
    private Button navBtnDashboard;

    @FXML
    private Button navBtnInventory;

    @FXML
    private Button navBtnLogout;

    @FXML
    private Button navBtnPurchase;

    @FXML
    private Button navBtnQuotation;

    @FXML
    private Button navBtnReport;

    @FXML
    private Button navBtnSale;

    @FXML
    private Button navBtnSupplier;

    @FXML
    private Button navBtnUsers;

    @FXML
    private Button navBtnYard;

    @FXML
    void clickBtnBackup(ActionEvent event) {

    }

    @FXML
    void clickBtnContCategory(ActionEvent event) throws IOException {
        Parent dashboardView = ContainerManagementSystem.fxmlLoader("ContCategory");
        setAnchorAlignment(dashboardView);
        mainPane.getChildren().setAll(dashboardView);
        currentWindowText.setText("Container Category Management");
    }

    @FXML
    void clickBtnContainer(ActionEvent event) throws IOException {
        Parent dashboardView = ContainerManagementSystem.fxmlLoader("Container");
        setAnchorAlignment(dashboardView);
        mainPane.getChildren().setAll(dashboardView);
        currentWindowText.setText("Container Management");
    }

    @FXML
    void clickBtnCustomer(ActionEvent event) throws IOException {
        Parent dashboardView = ContainerManagementSystem.fxmlLoader("Customer");
        setAnchorAlignment(dashboardView);
        mainPane.getChildren().setAll(dashboardView);
        currentWindowText.setText("Customer Management");
    }

    @FXML
    void clickBtnDashboard(ActionEvent event) throws IOException {
        Parent dashboardView = ContainerManagementSystem.fxmlLoader("Dashboard");
        setAnchorAlignment(dashboardView);
        mainPane.getChildren().setAll(dashboardView);
        currentWindowText.setText("Dashboard");
    }

    @FXML
    void clickBtnInventory(ActionEvent event) throws IOException {
        Parent dashboardView = ContainerManagementSystem.fxmlLoader("Inventory");
        setAnchorAlignment(dashboardView);
        mainPane.getChildren().setAll(dashboardView);
        currentWindowText.setText("Inventory Management");
    }

    @FXML
    void clickBtnPurchase(ActionEvent event) {

    }

    @FXML
    void clickBtnQuotation(ActionEvent event) {

    }

    @FXML
    void clickBtnReport(ActionEvent event) {

    }

    @FXML
    void clickBtnSale(ActionEvent event) {

    }

    @FXML
    void clickBtnSupplier(ActionEvent event) throws IOException {
        Parent dashboardView = ContainerManagementSystem.fxmlLoader("Supplier");
        setAnchorAlignment(dashboardView);
        mainPane.getChildren().setAll(dashboardView);
        currentWindowText.setText("Supplier Management");
    }

    @FXML
    void clickBtnUsers(ActionEvent event) throws IOException {
        Parent dashboardView = ContainerManagementSystem.fxmlLoader("Users");
        setAnchorAlignment(dashboardView);
        mainPane.getChildren().setAll(dashboardView);
        currentWindowText.setText("User Management");
    }

    @FXML
    void clickBtnYard(ActionEvent event) throws IOException {
        Parent dashboardView = ContainerManagementSystem.fxmlLoader("Yard");
        setAnchorAlignment(dashboardView);
        mainPane.getChildren().setAll(dashboardView);
        currentWindowText.setText("Yard Location Management");
    }
    
    @FXML
    void clickNavBtnLogout(ActionEvent event) throws IOException {
        ContainerManagementSystem.getScene().setRoot(ContainerManagementSystem.fxmlLoader("Login"));
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try{
            Parent dashboardView = ContainerManagementSystem.fxmlLoader("Dashboard");
            setAnchorAlignment(dashboardView);
            mainPane.getChildren().setAll(dashboardView);
        }catch (IOException e){
            e.printStackTrace();
        }        
    }
    
    private void setAnchorAlignment(Parent fxml) {
        AnchorPane.setTopAnchor(fxml, 0.0);
        AnchorPane.setBottomAnchor(fxml, 0.0);
        AnchorPane.setRightAnchor(fxml, 0.0);
        AnchorPane.setLeftAnchor(fxml, 0.0);
    }
    
}
