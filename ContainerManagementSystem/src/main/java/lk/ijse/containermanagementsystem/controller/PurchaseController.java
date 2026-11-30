package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.PurchaseOrder;
import lk.ijse.containermanagementsystem.model.table.PurchaseTbl;

public class PurchaseController implements Initializable {

    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colPoNo.setCellValueFactory(new PropertyValueFactory<>("poNo"));
        colSupplier.setCellValueFactory(new PropertyValueFactory<>("supplier"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colPaid.setCellValueFactory(new PropertyValueFactory<>("paid"));
        loadPurchaseTable();
        //=========================

        colStatus.setCellFactory(col -> new TableCell<PurchaseTbl, Void>() {

            Label labelRecieved = new Label("Recieved");

            {
                labelRecieved.setStyle(
                        "-fx-background-color: #143D2B;"
                        + "-fx-text-fill: #4ADE80;"
                        + "-fx-padding: 4px 12px;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-font-family:\"Google Sans\";"
                );
            }

            Label labelPending = new Label("Pending");

            {
                labelPending.setStyle(
                        "-fx-background-color: #493D32;"
                        + "-fx-text-fill: #EBC99D;"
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

                PurchaseTbl order = getTableRow().getItem();

                if (order.getStatus().equals("Recieved")) {
                    setGraphic(labelRecieved);
                } else {
                    setGraphic(labelPending);
                }

            }

        });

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
    
    //====================== Load Purchase Table ======================
    
    @FXML
    private TableColumn<PurchaseTbl, String> colDate;

    @FXML
    private TableColumn<PurchaseTbl, String> colPaid;

    @FXML
    private TableColumn<PurchaseTbl, String> colPoNo;

    @FXML
    private TableColumn<PurchaseTbl, Void> colStatus;

    @FXML
    private TableColumn<PurchaseTbl, String> colSupplier;

    @FXML
    private TableColumn<PurchaseTbl, String> colTotal;

    @FXML
    private TableView<PurchaseTbl> purchaseTbl;

    @FXML
    private Button recieveContainersBtn;

    @FXML
    private TextField searchText;

    @FXML
    void clickGetPurchaseInfo(MouseEvent event) {

    }

    @FXML
    void clickRecieveContainersBtn(ActionEvent event) {

    }

    @FXML
    void typeSearchText(KeyEvent event) {

    }
    
    public void loadPurchaseTable(){
        List<PurchaseOrder> poList = getAllPurchaseOrders();

        List<PurchaseTbl> poTblList = new ArrayList<PurchaseTbl>();

        for (PurchaseOrder po : poList) {
            LocalDate date = po.getOrderDate();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            String dateStr = date.format(formatter);

            
            PurchaseTbl poTbl = new PurchaseTbl(
                    po.getPoNo(),
                    getSupplierName(po.getSupplierId()),
                    dateStr,
                    po.getStatus(),
                    String.valueOf(po.getTotalAmount()),
                    String.valueOf(getPaidAmount(po.getPoId()))
            );
            
            poTblList.add(poTbl);
        }

        ObservableList<PurchaseTbl> obList = FXCollections.observableArrayList(poTblList);
        purchaseTbl.setItems(obList);
    }

    public List<PurchaseOrder> getAllPurchaseOrders(){
        List<PurchaseOrder> poList = new ArrayList<>();

        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM purchase_orders";

            Statement stmt = conn.createStatement();
            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int poId = result.getInt("po_id");
                String poNo = result.getString("po_no");
                int supplierId = result.getInt("supplier_id");
                int userId = result.getInt("user_id");
                LocalDate orderDate = result.getObject("order_date", LocalDate.class);
                String status = result.getString("status");
                double totalAmount = result.getDouble("total_amount");

                PurchaseOrder po = new PurchaseOrder(
                        poId,
                        poNo,
                        supplierId,
                        userId,
                        orderDate,
                        status,
                        totalAmount
                );

                poList.add(po);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return poList;
    }
    
    public double getPaidAmount(int poId){
        double paidAmount = 0;
        
        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT SUM(amount) AS paid FROM supplier_payments "
                    + "WHERE po_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);
            
            pstmt.setInt(1, poId);
            
            ResultSet result = pstmt.executeQuery();

            while (result.next()) {
                paidAmount = result.getDouble("paid");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return paidAmount;
    }
    
    public String getSupplierName(int suppId) {
        String name = null;

        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT supplier_name FROM suppliers "
                    + "WHERE supplier_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, suppId);

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {
                name = result.getString("supplier_name");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return name;
    }
}
