package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.ContainerCategory;
import lk.ijse.containermanagementsystem.model.PurchaseOrder;
import lk.ijse.containermanagementsystem.model.PurchaseOrderItem;
import lk.ijse.containermanagementsystem.model.Supplier;
import lk.ijse.containermanagementsystem.model.enums.ConditionGrade;
import lk.ijse.containermanagementsystem.model.enums.OrderStatus;
import lk.ijse.containermanagementsystem.model.enums.PaymentMethod;
import lk.ijse.containermanagementsystem.model.table.OrderLinesTbl;

public class NewPurchaseController implements Initializable {
    
    Connection conn;
    
    private final String QTY_REGEX = "^[1-9][0-9]*$";
    private final String PRICE_REGEX = "^(?!0+(\\.0{1,2})?$)[0-9]+(\\.[0-9]{1,2})?$";
    private final String PO_REGEX = "^PO-[0-9]{5}$";
    
    private double totalAmount = 0.0;
    
    private List<OrderLinesTbl> orderLinesTblList = new ArrayList<>();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCondition.setCellValueFactory(new PropertyValueFactory<>("condition"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colUnitCost.setCellValueFactory(new PropertyValueFactory<>("unitCost"));
        colLineTotal.setCellValueFactory(new PropertyValueFactory<>("lineTotal"));
        
        loadCategoryComboBox();
        loadSupplierComboBox();
        conditionComboBox.getItems().addAll(ConditionGrade.values());
        purchaseStatusBox.getItems().addAll(OrderStatus.values());
        purchaseStatusBox.getSelectionModel().select(OrderStatus.PENDING);
        purchaseStatusBox.setDisable(true);
        methodComboBox.getItems().addAll(PaymentMethod.values());
        orderDateTExt.setText(LocalDate.now().toString());
    }
    
    @FXML
    private Button backBtn;

    @FXML
    private AnchorPane subPane;

    @FXML
    void clickBackBtn(ActionEvent event) throws IOException {
        loadFxml("Purchase");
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
    
    //====================== Implementation ======================
    
    @FXML
    private Button addLineBtn;

    @FXML
    private TextField amountText;

    @FXML
    private Button cancelBtn;

    @FXML
    private ComboBox<ContainerCategory> categoryComboBox;

    @FXML
    private TableView<OrderLinesTbl> orderLinesTable;
    
    @FXML
    private TableColumn<OrderLinesTbl, String> colCategory;

    @FXML
    private TableColumn<OrderLinesTbl, String> colCondition;

    @FXML
    private TableColumn<OrderLinesTbl, Double> colLineTotal;

    @FXML
    private TableColumn<OrderLinesTbl, Integer> colQty;

    @FXML
    private TableColumn<OrderLinesTbl, Double> colUnitCost;

    @FXML
    private ComboBox<ConditionGrade> conditionComboBox;

    @FXML
    private ComboBox<PaymentMethod> methodComboBox;

    @FXML
    private TextField orderDateTExt;

    @FXML
    private TextField poNoText;

    @FXML
    private ComboBox<OrderStatus> purchaseStatusBox;

    @FXML
    private TextField qtyText;

    @FXML
    private Button saveOrderBtn;

    @FXML
    private ComboBox<Supplier> supplierComboBox;

    @FXML
    private Text totalLabel;

    @FXML
    private TextField unitCostText;

    @FXML
    void clickAddLineBtn(ActionEvent event) {
        String category = categoryComboBox.getSelectionModel().getSelectedItem().getCategoryName();
        String condition = conditionComboBox.getSelectionModel().getSelectedItem().getName();
        String qty = qtyText.getText();
        String unitCost = unitCostText.getText();
        
        if(qty.matches(QTY_REGEX) && unitCost.matches(PRICE_REGEX)){
            int qtyInt = Integer.parseInt(qty);
            double uCost = Double.parseDouble(unitCost);
            
            OrderLinesTbl oLinesTbl = new OrderLinesTbl(
                    category,
                    condition,
                    qtyInt,
                    uCost,
                    qtyInt * uCost            
            );
            
            orderLinesTblList.add(oLinesTbl);
            loadOrderLinesTbl();
            cleanOrderLineForm();
            
            totalAmount += qtyInt * uCost;
            totalLabel.setText(String.valueOf(totalAmount));
        }
    }
    
    private void loadOrderLinesTbl(){
        ObservableList<OrderLinesTbl> obList = FXCollections.observableArrayList(orderLinesTblList);
        orderLinesTable.setItems(obList);
    }

    @FXML
    void clickCancelBtn(ActionEvent event) {
        cleanFullOrderForm();
    }

    
    private void cleanOrderLineForm() {
        categoryComboBox.getSelectionModel().clearSelection();
        conditionComboBox.getSelectionModel().clearSelection();
        qtyText.clear();
        unitCostText.clear();
    }
    
    private void cleanFullOrderForm(){
        orderLinesTblList.clear();
        cleanOrderLineForm();
        loadOrderLinesTbl();
        totalAmount = 0;
        totalLabel.setText(String.valueOf(totalAmount));
        supplierComboBox.getSelectionModel().clearSelection();
        amountText.setText("");
        poNoText.setText("");
        methodComboBox.getSelectionModel().clearSelection();
    }
    
    public int getCategoryId(String name){
        try{
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT category_id FROM container_categories "
                    + "WHERE category_name = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);
            
            pstmt.setString(1, name);

            ResultSet result = pstmt.executeQuery();
            
            int categoryId = 0;
            while (result.next()) {
                categoryId = result.getInt("category_id");
            }
            
            pstmt.close();
            return categoryId;
            
        } catch (SQLException e) {
            return 0;
        }
    }
    
    //====================== Load Combo Boxes ======================
    
    private void loadCategoryComboBox() {

        List<ContainerCategory> categoryList = new ArrayList<ContainerCategory>();

        ObservableList<ContainerCategory> categoryObList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM container_categories ORDER BY category_name ASC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("category_id"));
                String name = result.getString("category_name");
                int size = Integer.parseInt(result.getString("size_ft"));
                String type = result.getString("container_type");
                String desc = result.getString("description");

                ContainerCategory cont = new ContainerCategory(
                        id, name, size, type, desc
                );
                categoryList.add(cont);
            }

            categoryObList.addAll(categoryList);

            categoryComboBox.setItems(categoryObList);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }
    
    private void loadSupplierComboBox() {

        List<Supplier> suppList = new ArrayList<Supplier>();

        ObservableList<Supplier> suppObList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM suppliers ORDER BY supplier_id ASC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("supplier_id"));
                String name = result.getString("supplier_name");
                
                Supplier sup = new Supplier(
                        id, name, null, null, null, null, null
                );
                suppList.add(sup);
            }

            suppObList.addAll(suppList);

            supplierComboBox.setItems(suppObList);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }
    
    //====================== Handle Purchase Orders ======================
    
    @FXML
    void clickSaveOrderBtn(ActionEvent event) {
        String poNo = null;
        int supplierId = 0;
        int userId = 0;
        LocalDate orderDate = null;
        String status = null;
        double totalAmount = 0;
        List<PurchaseOrderItem> orderItemList = new ArrayList<>();
        
        double paidAmount = 0;
        String method = null;

        try {
            poNo = poNoText.getText();
            supplierId = supplierComboBox.getSelectionModel().getSelectedItem().getSupplierId();
            userId = LoginController.loginUser.getUserId();
            orderDate = LocalDate.now();
            status = purchaseStatusBox.getSelectionModel().getSelectedItem().getName();
            totalAmount = Double.parseDouble(totalLabel.getText());
            paidAmount = Double.parseDouble(amountText.getText());
            method = methodComboBox.getSelectionModel().getSelectedItem().getName();
            
        } catch (Exception e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Please fill all fields!");
            return;
        }

        if (!poNo.matches(PO_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid PO number!");
        } else if (supplierId == 0) {
            Notify.showErrorNotification("Error", "Invalid supplier!");
        } else if (userId == 0) {
            Notify.showErrorNotification("Error", "Invalid user!");
        } else if (orderDate == null) {
            Notify.showErrorNotification("Error", "Invalid date!");
        } else if (status == null) {
            Notify.showErrorNotification("Error", "Invalid status!");
        } else if (totalAmount == 0) {
            Notify.showErrorNotification("Error", "Invalid amount!");
        } else if (orderLinesTblList.size() == 0) {
            Notify.showErrorNotification("Error", "Empty purchase order!");
        } else {
            PurchaseOrder order = new PurchaseOrder(
                    0,
                    poNo,
                    supplierId,
                    userId,
                    orderDate,
                    status,
                    totalAmount
            );

            for (OrderLinesTbl olTbl : orderLinesTblList) {
                PurchaseOrderItem poItem = new PurchaseOrderItem();
                poItem.setQuantity(olTbl.getQty());
                poItem.setConditionGrade(olTbl.getCondition());
                poItem.setUnitCost(olTbl.getUnitCost());
                poItem.setCategoryId(getCategoryId(olTbl.getCategory()));

                orderItemList.add(poItem);
            }

            order.setPoItemList(orderItemList);
            placeOrder(order, paidAmount, method);
            cleanFullOrderForm();
        }

    }
    
    public void placeOrder(PurchaseOrder order, double paidAmount, String method) {

        Connection conn = null;
        int orderId = 0;
        try {

            conn = DBConnection.getInstance().getConnection();

            conn.setAutoCommit(false);

            String query = "INSERT INTO purchase_orders ("
                    + "po_no, "
                    + "supplier_id, "
                    + "user_id, "
                    + "order_date, "
                    + "status, "
                    + "total_amount"
                    + ") "
                    + "VALUES(?,?,?,?,?,?)";

            PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            pstmt.setString(1, order.getPoNo());
            pstmt.setInt(2, order.getSupplierId());
            pstmt.setInt(3, order.getUserId());
            pstmt.setObject(4, order.getOrderDate());
            pstmt.setString(5, order.getStatus());
            pstmt.setDouble(6, order.getTotalAmount());

            int result = pstmt.executeUpdate();

            if (result > 0) {

                ResultSet rs = pstmt.getGeneratedKeys();

                if (rs.next()) {

                    if (rs.getInt(1) != 0) {

                        orderId = rs.getInt(1);

                        order.setPoId(orderId);
                        addOrderDetails(conn, order);
                        Notify.showNotification("Success", "Purchase Order placed succefully!");
                        
                        if(paidAmount > 0){
                            recordPayment(order, paidAmount, method);
                            Notify.showNotification("Success", "Payment recorded succefully!");

                        }
                       
                        cleanFullOrderForm();

                    } else {
                        throw new SQLException("Something went wrong!");
                    }

                } else {
                    throw new SQLException("Something went wrong!");
                }

            } else {
                Notify.showErrorNotification("Error", "Something went wrong!");
                throw new SQLException("Something went wrong!");
            }

            conn.commit();

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
                System.out.println(ex.getMessage());
            }
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
            
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
                System.out.println(ex.getMessage());
            }
        }
    }

    public void addOrderDetails(Connection conn, PurchaseOrder order) throws Exception {

        for (PurchaseOrderItem orderDetails : order.getPoItemList()) {
            
            String query = "INSERT INTO purchase_order_items ("
                    + "po_id, "
                    + "category_id, "
                    + "condition_grade, "
                    + "quantity, "
                    + "unit_cost"
                    + ") "
                    + "VALUES(?,?,?,?,?)";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, order.getPoId());
            pstmt.setInt(2, orderDetails.getCategoryId());
            pstmt.setString(3, orderDetails.getConditionGrade());
            pstmt.setInt(4, orderDetails.getQuantity());
            pstmt.setDouble(5, orderDetails.getUnitCost());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                System.out.println("Purchase Order Item details added!");
            } else {
                System.out.println("Something Went wrong!");
            }
        }
    }
    
    public void recordPayment(PurchaseOrder order, double amount, String method) throws SQLException {
        
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String refNo = "SUP-"+dateTime.format(formatter);
        
        String refno = null;
        String query = "INSERT INTO supplier_payments ("
                + "po_id, "
                + "user_id, "
                + "amount, "
                + "payment_method, "
                + "payment_date, "
                + "reference_no) "
                + "VALUES(?,?,?,?,?,?)";

        PreparedStatement pstmt = conn.prepareStatement(query);

        pstmt.setInt(1, order.getPoId());
        pstmt.setInt(2, order.getUserId());
        pstmt.setDouble(3, amount);
        pstmt.setString(4, method);
        pstmt.setObject(5, order.getOrderDate());
        pstmt.setString(6, refNo);
        

        int result = pstmt.executeUpdate();

        if (result > 0) {
            System.out.println("Payment record added!");
        } else {
            System.out.println("Something Went wrong!");
        }
    }

}
