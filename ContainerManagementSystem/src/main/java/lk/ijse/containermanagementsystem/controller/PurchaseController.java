package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
import lk.ijse.containermanagementsystem.model.Container;
import lk.ijse.containermanagementsystem.model.PurchaseOrder;
import lk.ijse.containermanagementsystem.model.PurchaseOrderItem;
import lk.ijse.containermanagementsystem.model.enums.ContainerStatus;
import lk.ijse.containermanagementsystem.model.enums.OrderStatus;
import lk.ijse.containermanagementsystem.model.enums.YardSlotStatus;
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

            Label labelRecieved = new Label("Received");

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

                if (order.getStatus().equals("Received")) {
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
    void clickRecieveContainersBtn(ActionEvent event) {
        PurchaseTbl selectedPurchase = purchaseTbl.getSelectionModel().getSelectedItem();

        if (selectedPurchase == null) {
            Notify.showErrorNotification("Error", "Please select a purchase order!");
            return;         
        }

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT po_id FROM purchase_orders WHERE po_no = ?";

            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, selectedPurchase.getPoNo());

                try (ResultSet result = pstmt.executeQuery()) {

                    if (result.next()) {

                        int poId = result.getInt("po_id");

                        recieveContainers(poId);

                    } else {

                        Notify.showErrorNotification("Error", "Purchase order not found!");
                    }
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            Notify.showErrorNotification(
                    "Error",
                    "Unable to retrieve purchase order!"
            );
        }
    }

    public void recieveContainers(int id){
        try {

            conn = DBConnection.getInstance().getConnection();

            boolean previousAutoCommit = conn.getAutoCommit();

            conn.setAutoCommit(false);

            try {

                String poQuery = "SELECT status FROM purchase_orders "
                        + "WHERE po_id = ? FOR UPDATE";

                try (PreparedStatement pstmt = conn.prepareStatement(poQuery)) {

                    pstmt.setInt(1, id);

                    try (ResultSet result = pstmt.executeQuery()) {

                        if (!result.next()) {
                            throw new SQLException("Purchase order not found!");
                        }

                        if ("Received".equalsIgnoreCase(
                                result.getString("status"))) {
                            throw new SQLException(
                                    "This purchase order has already been received!"
                            );
                        }
                    }
                }

                List<PurchaseOrderItem> itemList = getPurchaseItems(id);

                if (itemList.isEmpty()) {
                    throw new SQLException("Purchase order has no items!");
                }

                int totalQuantity = 0;

                for (PurchaseOrderItem item : itemList) {
                    totalQuantity += item.getQuantity();
                }

                List<Integer> locationList = getAvailableLocations(totalQuantity);

                if (locationList.size() != totalQuantity) {
                    throw new SQLException("Not enough available yard locations! ");
                }

                int locationIndex = 0;

                for (PurchaseOrderItem item : itemList) {

                    for (int i = 0; i < item.getQuantity(); i++) {

                        int locationId = locationList.get(locationIndex++);

                        double sellingPrice = item.getUnitCost()*110/(double)100;

                        String containerNo = generateContainerNo();

                        Container cont = new Container(
                                0,
                                containerNo,
                                item.getCategoryId(),
                                locationId,
                                id,
                                item.getConditionGrade(),
                                "Available",
                                item.getUnitCost(),
                                sellingPrice
                        );

                        addContainer(cont);
                        
                        try {
                            Thread.sleep(1);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            break;
                        }
                    }
                }

                String updateQuery = "UPDATE purchase_orders "
                        + "SET status = 'Received' "
                        + "WHERE po_id = ?";

                try (PreparedStatement pstmt = conn.prepareStatement(updateQuery)) {

                    pstmt.setInt(1, id);

                    if (pstmt.executeUpdate() != 1) {
                        throw new SQLException("Unable to update purchase order status!");
                    }
                }
                
                conn.commit();
                loadPurchaseTable();

                Notify.showNotification("Success", totalQuantity + " containers received successfully!"
                );

            } catch (Exception e) {

                conn.rollback();

                e.printStackTrace();

                Notify.showErrorNotification(
                        "Receiving Failed",
                        e.getMessage()
                );

            } finally {

                conn.setAutoCommit(previousAutoCommit);
            }

        } catch (SQLException e) {

            e.printStackTrace();

            Notify.showErrorNotification(
                    "Database Error",
                    "Unable to receive containers!"
            );
        }
    }
    
    public List<PurchaseOrderItem> getPurchaseItems(int poId){
        List<PurchaseOrderItem> itemList = new ArrayList<>();

        try {

            String query = "SELECT * "
                    + "FROM purchase_order_items "
                    + "WHERE po_id = ? "
                    + "ORDER BY po_item_id ASC";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, poId);

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {

                PurchaseOrderItem item = new PurchaseOrderItem(
                        result.getInt("po_item_id"),
                        result.getInt("po_id"),
                        result.getInt("category_id"),
                        result.getString("condition_grade"),
                        result.getInt("quantity"),
                        result.getDouble("unit_cost")
                );

                itemList.add(item);
            }

            pstmt.close();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to retrieve purchase items!", e);
        }

        return itemList;
    }
    
    public List<Integer> getAvailableLocations(int count){
        List<Integer> locationList = new ArrayList<>();

        try {

            String query = "SELECT location_id "
                    + "FROM yard_locations "
                    + "WHERE status = ? "
                    + "ORDER BY location_id ASC "
                    + "LIMIT ? FOR UPDATE";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, YardSlotStatus.FREE.getName());
            pstmt.setInt(2, count);

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {
                locationList.add(result.getInt("location_id"));
            }

            pstmt.close();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to retrieve available locations!", e);
        }

        return locationList;
    }
    
    public String generateContainerNo() {
        
        String contNo = "SCC" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyMMddHHmmssSSS"));
        
        return contNo;
    }
    
    public void addContainer(Container cont) throws SQLException{

        String query = "INSERT INTO containers("
                + "container_no,"
                + "category_id,"
                + "location_id,"
                + "po_id,"
                + "condition_grade,"
                + "status,"
                + "purchase_cost,"
                + "selling_price) "
                + "VALUES(?,?,?,?,?,?,?,?)";

        int containerId;

        try (PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, cont.getContainerNo());
            pstmt.setInt(2, cont.getCategoryId());
            pstmt.setInt(3, cont.getLocationId());
            pstmt.setInt(4, cont.getPoId());
            pstmt.setString(5, cont.getConditionGrade());
            pstmt.setString(6, cont.getStatus());
            pstmt.setDouble(7, cont.getPurchaseCost());
            pstmt.setDouble(8, cont.getSellingPrice());

            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {

                if (!keys.next()) {
                    throw new SQLException("Unable to retrieve container ID!");
                }

                containerId = keys.getInt(1);
            }
        }

        updateSelectedLocation(cont.getLocationId());

        String movementQuery = "INSERT INTO stock_movements("
                + "container_id, from_location_id, to_location_id, "
                + "user_id, movement_type, moved_at) "
                + "VALUES(?, NULL, ?, ?, 'Received', ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(movementQuery)) {

            pstmt.setInt(1, containerId);
            pstmt.setInt(2, cont.getLocationId());
            pstmt.setInt(3, LoginController.loginUser.getUserId());

            pstmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));

            pstmt.executeUpdate();
        }

    }
    
    public void updateSelectedLocation(Integer id) throws SQLException {
        String query = "UPDATE yard_locations SET status = ? "
                + "WHERE location_id = ? AND status = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, YardSlotStatus.OCCUPIED.getName());
            pstmt.setInt(2, id);
            pstmt.setString(3, YardSlotStatus.FREE.getName());

            int result = pstmt.executeUpdate();

            if (result != 1) {
                throw new SQLException( "Unable to occupy yard location: " + id);
            }
        }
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

            String query = "SELECT * FROM purchase_orders ORDER BY po_id DESC";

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
    
    // ================ Search Purchase Orders ===================
    
    @FXML
    private TextField searchText;

    @FXML
    void typeSearchText(KeyEvent event) {
        String text = searchText.getText().trim();

        if (text.isEmpty()) {
            loadPurchaseTable();
        } else {
            loadSearchPurchaseTable(text);
        }
    }
    
    public List<PurchaseOrder> searchPurchaseOrders(String searchText) {

        List<PurchaseOrder> poList = new ArrayList<>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM purchase_orders "
                    + "WHERE po_no LIKE ? "
                    + "ORDER BY po_id DESC";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, "%" + searchText + "%");

            ResultSet result = pstmt.executeQuery();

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

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return poList;
    }
    
    public void loadSearchPurchaseTable(String searchText) {

        List<PurchaseOrder> poList = searchPurchaseOrders(searchText);

        List<PurchaseTbl> poTblList = new ArrayList<>();

        for (PurchaseOrder po : poList) {

            LocalDate date = po.getOrderDate();

            DateTimeFormatter formatter
                    = DateTimeFormatter.ofPattern("dd-MM-yyyy");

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

        ObservableList<PurchaseTbl> obList
                = FXCollections.observableArrayList(poTblList);

        purchaseTbl.setItems(obList);
    }

}


