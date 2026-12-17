package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.model.User;
import lk.ijse.containermanagementsystem.controller.LoginController;
import lk.ijse.containermanagementsystem.db.DBConnection;

public class LayoutController implements Initializable{

    User user;
    Connection conn;
    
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
    private Label roleNameText;

    @FXML
    private Label usernameText;

    @FXML
    void clickBtnBackup(ActionEvent event) throws IOException {
        loadFxml("Backup");
        currentWindowText.setText("Backup & Restore");
    }

    @FXML
    void clickBtnContCategory(ActionEvent event) throws IOException {
        loadFxml("ContCategory");
        currentWindowText.setText("Container Category Management");
    }

    @FXML
    void clickBtnContainer(ActionEvent event) throws IOException {
        loadFxml("Container");
        currentWindowText.setText("Container Management");
    }

    @FXML
    void clickBtnCustomer(ActionEvent event) throws IOException {
        loadFxml("Customer");
        currentWindowText.setText("Customer Management");
    }

    @FXML
    void clickBtnDashboard(ActionEvent event) throws IOException {
        loadFxml("Dashboard");
        currentWindowText.setText("Dashboard");
    }

    @FXML
    void clickBtnInventory(ActionEvent event) throws IOException {
        loadFxml("Inventory");
        currentWindowText.setText("Inventory Management");
    }

    @FXML
    void clickBtnPurchase(ActionEvent event) throws IOException {
        loadFxml("Purchase");
        currentWindowText.setText("Purchase Management");
    }

    @FXML
    void clickBtnQuotation(ActionEvent event) throws IOException {
        loadFxml("Quotation");
        currentWindowText.setText("Quotation Management");
    }

    @FXML
    void clickBtnReport(ActionEvent event) throws IOException {
        loadFxml("Report");
        currentWindowText.setText("Reports");
    }

    @FXML
    void clickBtnSale(ActionEvent event) throws IOException {
        loadFxml("Sale");
        currentWindowText.setText("Sales Management");
    }

    @FXML
    void clickBtnSupplier(ActionEvent event) throws IOException {
        loadFxml("Supplier");
        currentWindowText.setText("Supplier Management");
    }

    @FXML
    void clickBtnUsers(ActionEvent event) throws IOException {
        loadFxml("Users");
        currentWindowText.setText("User Management");
    }

    @FXML
    void clickBtnYard(ActionEvent event) throws IOException {
        loadFxml("Yard");
        currentWindowText.setText("Yard Location Management");
    }
    
    @FXML
    void clickNavBtnLogout(ActionEvent event) throws IOException {
        ContainerManagementSystem.getScene().setRoot(ContainerManagementSystem.fxmlLoader("Login"));
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        usernameText.setText(LoginController.loginUser.getFullName());
        String roleName = null;
        
        try{
            conn = DBConnection.getInstance().getConnection();

            roleName = getRoleNameById(LoginController.loginUser.getRoleId());
        
        } catch (Exception e){
            e.printStackTrace();
        }
        
        roleNameText.setText(roleName);
        
        try{
            loadFxml("Dashboard");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
    
    private void loadFxml (String fxml)throws IOException {
        Parent parent = ContainerManagementSystem.fxmlLoader(fxml);
        setAnchorAlignment(parent);
        mainPane.getChildren().setAll(parent);
    }
    
    private void setAnchorAlignment(Parent fxml) {
        AnchorPane.setTopAnchor(fxml, 0.0);
        AnchorPane.setBottomAnchor(fxml, 0.0);
        AnchorPane.setRightAnchor(fxml, 0.0);
        AnchorPane.setLeftAnchor(fxml, 0.0);
    }
    
    public String getRoleNameById(int roleId) throws SQLException {
        String query = "SELECT role_name FROM roles WHERE role_id = ?";

        try (PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setInt(1, roleId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role_name");
                }
            }
        }

        return null;
    }
}
