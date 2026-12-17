package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
import java.sql.Types;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.Container;
import lk.ijse.containermanagementsystem.model.Customer;
import lk.ijse.containermanagementsystem.model.Quotation;
import lk.ijse.containermanagementsystem.model.enums.PaymentMethod;
import lk.ijse.containermanagementsystem.model.enums.PaymentStatus;
import lk.ijse.containermanagementsystem.model.table.QuotaContainerTbl;
import lk.ijse.containermanagementsystem.model.table.QuotaItemTbl;

public class NewSaleController implements Initializable {

    Connection conn;
    private List<QuotaItemTbl> quotaItemTblList = new ArrayList<>();
    private final String INVNO_REGEX = "^INV-[0-9]{5}$";
    private final String PRICE_REGEX = "^[0-9]+(\\.[0-9]{1,2})?$";

    double subtotalAmount = 0.00;
    double totalAmount = 0.00;
    double balance = 0.00;
    double discount = 0;
    double paidAmount = 0;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colAllCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colAllContainerNo.setCellValueFactory(new PropertyValueFactory<>("contNo"));
        colAllPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colContainerNo.setCellValueFactory(new PropertyValueFactory<>("contNo"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colNo.setCellValueFactory(new PropertyValueFactory<>("no"));
        
        loadCustomerComboBox();
        loadContainerTable();
        paymentMethodBox.getItems().addAll(PaymentMethod.values());
        loadQuotationComboBox();
    }
    
    @FXML
    private Button backBtn;

    @FXML
    private AnchorPane subPane;

    @FXML
    void clickBackBtn(ActionEvent event) throws IOException {
        loadFxml("Sale");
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

    // ================== Implementation ==================
    
    @FXML
    private Button addItemBtn;

    @FXML
    private Text balanceText;

    @FXML
    private Button cancelBtn;

    @FXML
    private TableView<QuotaContainerTbl> containerTbl;
    
    @FXML
    private TableColumn<QuotaContainerTbl, String> colAllCategory;

    @FXML
    private TableColumn<QuotaContainerTbl, String> colAllContainerNo;

    @FXML
    private TableColumn<QuotaContainerTbl, String> colAllPrice;

    @FXML
    private TableView<QuotaItemTbl> saleItemTable;
    
    @FXML
    private TableColumn<QuotaItemTbl, String> colCategory;

    @FXML
    private TableColumn<QuotaItemTbl, String> colContainerNo;

    @FXML
    private TableColumn<QuotaItemTbl, Integer> colNo;

    @FXML
    private TableColumn<QuotaItemTbl, String> colPrice;

    @FXML
    private VBox containerVBox;

    @FXML
    private ComboBox<Customer> customerComboBox;
    
    @FXML
    private ComboBox<PaymentMethod> paymentMethodBox;

    @FXML
    private TextField discountText;

    @FXML
    private TextField invoiceNoText;

    @FXML
    private TextField paidText;

    @FXML
    private ComboBox<Quotation> quotaComboBox;

    @FXML
    private Button saveSaleBtn;

    @FXML
    private Text subtotalText;

    @FXML
    private Text totalText;

    @FXML
    void clickAddItemBtn(ActionEvent event) {
        QuotaContainerTbl selectedContainer
                = containerTbl.getSelectionModel().getSelectedItem();

        if (selectedContainer == null) {
            Notify.showErrorNotification("Error", "Please select a container!");
            return;
        }

        for (QuotaItemTbl item : quotaItemTblList) {
            if (item.getId() == selectedContainer.getId()) {
                Notify.showErrorNotification("Error", "Container already added!");
                return;
            }
        }

        int containerId = selectedContainer.getId();
        String category = selectedContainer.getCategory();
        String contNo = selectedContainer.getContNo();
        double price = Double.parseDouble(selectedContainer.getPrice());

        QuotaItemTbl item = new QuotaItemTbl(
                quotaItemTblList.size() + 1,
                containerId,
                category,
                contNo,
                String.valueOf(price)
        );

        quotaItemTblList.add(item);

        loadQuotaItemTable();

        subtotalAmount += price;

        subtotalText.setText(String.format("%.2f", subtotalAmount));
        

        if (PRICE_REGEX.matches(discountText.getText())) {
            discount = Double.parseDouble(discountText.getText());
        }
        
        if (PRICE_REGEX.matches(paidText.getText())) {
            paidAmount = Double.parseDouble(paidText.getText());
        }

        totalAmount = subtotalAmount - discount;
        balance = subtotalAmount - discount - paidAmount;
        
        totalText.setText(String.format("%.2f", totalAmount));
        balanceText.setText(String.format("%.2f", balance));
    }

    @FXML
    void typeDiscount(KeyEvent event) {
        if(discountText.getText().matches(PRICE_REGEX)){
            discount = Double.parseDouble(discountText.getText());
            totalAmount = subtotalAmount - discount;
            totalText.setText(String.valueOf(totalAmount));
            
            if(paidText.getText().isEmpty()){
                balanceText.setText(String.valueOf(totalAmount));

            }
        }
    }

    @FXML
    void typePaidAmount(KeyEvent event) {
        if(paidText.getText().matches(PRICE_REGEX)){
            
            paidAmount = Double.parseDouble(paidText.getText());
            
            if (discount == 0) {
                
                balance = subtotalAmount - paidAmount;
            
            } else {
                
                balance = subtotalAmount - discount - paidAmount;
            
            }
            
            balanceText.setText(String.valueOf(balance));
        }
    }
    
    @FXML
    void selectQuotation(ActionEvent event) {
        
        Quotation selectedQuotation
                = quotaComboBox.getSelectionModel().getSelectedItem();

        if (selectedQuotation == null) {
            return;
        }

        quotaItemTblList.clear();
        loadQuotaItemTable();

        discountText.setText("");
        paidText.setText("");

        discount = 0;
        paidAmount = 0;

        if (selectedQuotation.getqNo().equals("None")) {

            containerVBox.setDisable(false);

            customerComboBox.getSelectionModel().clearSelection();
            customerComboBox.setDisable(false);

            subtotalAmount = 0;
            totalAmount = 0;
            balance = 0;

            subtotalText.setText("0.00");
            totalText.setText("0.00");
            balanceText.setText("0.00");
            return;
        }

        containerVBox.setDisable(true);

        int cusId = selectedQuotation.getCustomerId();

        for (Customer cus : customerComboBox.getItems()) {

            if (cus.getCustomerId() == cusId) {

                customerComboBox.getSelectionModel().select(cus);
                customerComboBox.setDisable(true);
                break;
            }
        }

        getQuotationItems(selectedQuotation.getQuotationId());

        subtotalAmount = 0;

        for (QuotaItemTbl item : quotaItemTblList) {

            subtotalAmount += Double.parseDouble(item.getPrice());

        }

        totalAmount = subtotalAmount - discount;
        balance = totalAmount - paidAmount;

        subtotalText.setText(String.format("%.2f", subtotalAmount));
        totalText.setText(String.format("%.2f", totalAmount));
        balanceText.setText(String.format("%.2f", balance));
    }
    
    @FXML
    void clickCancelBtn(ActionEvent event) {
        cleanFullForm();
    }
    
    public void cleanFullForm(){
        
        invoiceNoText.clear();
        discountText.clear();
        paidText.clear();

        customerComboBox.getSelectionModel().clearSelection();
        quotaComboBox.getSelectionModel().selectFirst();
        paymentMethodBox.getSelectionModel().clearSelection();

        customerComboBox.setDisable(false);
        containerVBox.setDisable(false);

        quotaItemTblList.clear();
        saleItemTable.getItems().clear();

        subtotalAmount = 0.00;
        totalAmount = 0.00;
        balance = 0.00;
        discount = 0.00;
        paidAmount = 0.00;

        subtotalText.setText("0.00");
        totalText.setText("0.00");
        balanceText.setText("0.00");

        containerTbl.getSelectionModel().clearSelection();

        loadContainerTable();
    }
    
    //=================== LOAD COMBO BOXES AND TABLES ======================
    
    private void loadCustomerComboBox() {

        List<Customer> cusList = new ArrayList<Customer>();

        ObservableList<Customer> cusObList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM customers ORDER BY customer_id ASC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("customer_id"));
                String name = result.getString("customer_name");

                Customer cus = new Customer(
                        id, name, null, null, null, null, null
                );
                cusList.add(cus);
            }

            cusObList.addAll(cusList);

            customerComboBox.setItems(cusObList);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }
    
    private void loadQuotationComboBox() {

        List<Quotation> quotationList = new ArrayList<Quotation>();
        
        Quotation none = new Quotation(-1, "None", 0, 0, null, null, null, 0);
        
        quotationList.add(none);

        ObservableList<Quotation> quotationObList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT quotation_id, quotation_no, customer_id, total_amount "
                    + "FROM quotations WHERE status = 'Accepted'"
                    + "ORDER BY quotation_id ASC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {

                int id = result.getInt("quotation_id");
                String quotationNo = result.getString("quotation_no");
                int cid = result.getInt("customer_id");
                double amount = result.getDouble("total_amount");

                Quotation quotation = new Quotation(
                        id, quotationNo, cid, 0, null, null, null, amount
                );

                quotationList.add(quotation);
            }

            quotationObList.addAll(quotationList);

            quotaComboBox.setItems(quotationObList);
            
            quotaComboBox.getSelectionModel().select(none);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }

    public List<Container> getAllContainers() {
        List<Container> contList = new ArrayList<Container>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM containers WHERE status = 'Available'";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("container_id"));
                String no = result.getString("container_no");
                int categoryId = Integer.parseInt(result.getString("category_id"));
                int locationId = Integer.parseInt(result.getString("location_id"));
                Integer poId = result.getInt("po_id");
                String condition = result.getString("condition_grade");
                String status = result.getString("status");
                double purchaseCost = result.getDouble("purchase_cost");
                double sellingPrice = result.getDouble("selling_price");

                Container cont = new Container(
                        id, no, categoryId, locationId, poId, condition, status, purchaseCost, sellingPrice
                );
                contList.add(cont);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return contList;
    }

    public void loadContainerTable() {
        List<Container> contList = getAllContainers();

        List<QuotaContainerTbl> contTblList = new ArrayList<QuotaContainerTbl>();

        for (Container c : contList) {
            QuotaContainerTbl contTbl = new QuotaContainerTbl(
                    c.getContainerId(),
                    c.getContainerNo(),
                    getCategoryName(c.getCategoryId()),
                    String.valueOf(c.getSellingPrice())
            );
            contTblList.add(contTbl);
        }

        ObservableList<QuotaContainerTbl> obList = FXCollections.observableArrayList(contTblList);
        containerTbl.setItems(obList);
    }

    public String getCategoryName(int id) {
        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT category_name FROM container_categories "
                    + "WHERE category_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, id);

            ResultSet result = pstmt.executeQuery();

            String categoryName = null;
            while (result.next()) {
                categoryName = result.getString("category_name");
            }

            pstmt.close();
            return categoryName;

        } catch (SQLException e) {
            return null;
        }
    }

    private void loadQuotaItemTable() {

        ObservableList<QuotaItemTbl> obList
                = FXCollections.observableArrayList(quotaItemTblList);

        saleItemTable.setItems(obList);
    }

    private void getQuotationItems(int id){
        if(id < 1){
            return;
        }    
        
        quotaItemTblList.clear();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT qi.container_id, qi.unit_price, "
                    + "c.container_no, cc.category_name "
                    + "FROM quotation_items qi "
                    + "INNER JOIN containers c "
                    + "ON qi.container_id = c.container_id "
                    + "INNER JOIN container_categories cc "
                    + "ON c.category_id = cc.category_id "
                    + "WHERE qi.quotation_id = ? "
                    + "ORDER BY qi.quotation_item_id ASC";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, id);

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {

                int containerId = result.getInt("container_id");
                String category = result.getString("category_name");
                String containerNo = result.getString("container_no");
                double price = result.getDouble("unit_price");

                QuotaItemTbl item = new QuotaItemTbl(
                        quotaItemTblList.size() + 1,
                        containerId,
                        category,
                        containerNo,
                        String.valueOf(price)
                );

                quotaItemTblList.add(item);
            }

            pstmt.close();

            loadQuotaItemTable();

        } catch (SQLException e) {

            e.printStackTrace();
            Notify.showErrorNotification("Error", "Unable to load quotation items!");

        }
        
    }
    
    // ================== Record Sale ==================
    
        @FXML
    void clickSaveSaleBtn(ActionEvent event) {

        // ================= Validation =================
        
        String invoiceNo = invoiceNoText.getText().trim();

        if (!invoiceNo.matches(INVNO_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid invoice number!");
            return;
        }

        Customer selectedCustomer = customerComboBox.getSelectionModel().getSelectedItem();

        if (selectedCustomer == null) {
            Notify.showErrorNotification("Error", "Please select a customer!");
            return;
        }

        if (quotaItemTblList.isEmpty()) {
            Notify.showErrorNotification("Error", "Please add at least one container!");
            return;
        }

        if (!discountText.getText().isEmpty()
                && !discountText.getText().matches(PRICE_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid discount amount!");
            return;
        }

        if (!paidText.getText().isEmpty()
                && !paidText.getText().matches(PRICE_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid paid amount!");
            return;
        }

        double saleSubtotal = 0;

        for (QuotaItemTbl item : quotaItemTblList) {
            saleSubtotal += Double.parseDouble(item.getPrice());
        }

        double saleDiscount = discountText.getText().isEmpty()
                ? 0 : Double.parseDouble(discountText.getText());

        double salePaid = paidText.getText().isEmpty()
                ? 0 : Double.parseDouble(paidText.getText());

        if (saleDiscount > saleSubtotal) {
            Notify.showErrorNotification("Error", "Discount cannot exceed subtotal!");
            return;
        }

        double saleTotal = saleSubtotal - saleDiscount;

        if (salePaid > saleTotal) {
            Notify.showErrorNotification("Error", "Paid amount cannot exceed total amount!");
            return;
        }

        if (salePaid > 0 && paymentMethodBox.getValue() == null) {
            Notify.showErrorNotification("Error", "Please select a payment method!");
            return;
        }

        int customerId = selectedCustomer.getCustomerId();
        int userId = LoginController.loginUser.getUserId();

        Quotation selectedQuotation = quotaComboBox.getValue();

        Integer quotationId = null;

        if (selectedQuotation != null
                && !selectedQuotation.getqNo().equals("None")) {
            quotationId = selectedQuotation.getQuotationId();
        }

        String paymentStatus;

        if (salePaid == 0) {
            paymentStatus = PaymentStatus.UNPAID.getName();
        } else if (salePaid == saleTotal) {
            paymentStatus = PaymentStatus.PAID.getName();
        } else {
            paymentStatus = PaymentStatus.PARTIAL.getName();
        }

        // ================= Trasnsaction =================
        try {

            conn = DBConnection.getInstance().getConnection();

            boolean previousAutoCommit = conn.getAutoCommit();

            conn.setAutoCommit(false);

            try {

                // =============== Record Sale =================
                
                String saleQuery = "INSERT INTO sales "
                        + "(invoice_no, "
                        + "customer_id, "
                        + "user_id, "
                        + "quotation_id, "
                        + "sale_date, "
                        + "discount, "
                        + "total_amount, "
                        + "payment_status) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                int saleId;

                try (PreparedStatement pstmt = conn.prepareStatement(
                        saleQuery, Statement.RETURN_GENERATED_KEYS)) {

                    pstmt.setString(1, invoiceNo);
                    pstmt.setInt(2, customerId);
                    pstmt.setInt(3, userId);

                    if (quotationId == null) {
                        pstmt.setNull(4, Types.INTEGER);
                    } else {
                        pstmt.setInt(4, quotationId);
                    }

                    pstmt.setDate(5, java.sql.Date.valueOf(LocalDate.now()));
                    pstmt.setDouble(6, saleDiscount);
                    pstmt.setDouble(7, saleTotal);
                    pstmt.setString(8, paymentStatus);

                    pstmt.executeUpdate();

                    try (ResultSet keys = pstmt.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new SQLException("Unable to retrieve sale ID!");
                        }

                        saleId = keys.getInt(1);
                    }
                }

                // ============== Record Sale Items ===============
                String itemQuery = "INSERT INTO sale_items "
                        + "(sale_id, container_id, unit_price) "
                        + "VALUES (?, ?, ?)";

                // ============== Update Containers, Yard Locations and Movement History ==============
                
                String containerQuery = "SELECT status, location_id "
                        + "FROM containers "
                        + "WHERE container_id = ? FOR UPDATE";

                String updateContainerQuery = "UPDATE containers "
                        + "SET status = 'Sold', location_id = NULL "
                        + "WHERE container_id = ?";

                String updateLocationQuery = "UPDATE yard_locations "
                        + "SET status = 'Free' "
                        + "WHERE location_id = ?";

                String movementQuery = "INSERT INTO stock_movements "
                        + "(container_id, "
                        + "from_location_id, "
                        + "to_location_id, "
                        + "user_id, "
                        + "movement_type, "
                        + "moved_at) "
                        + "VALUES (?, ?, NULL, ?, 'Sold', ?)";

                try (
                        PreparedStatement itemStmt = conn.prepareStatement(itemQuery); 
                        PreparedStatement containerStmt = conn.prepareStatement(containerQuery); 
                        PreparedStatement updateContainerStmt = conn.prepareStatement(updateContainerQuery); 
                        PreparedStatement updateLocationStmt = conn.prepareStatement(updateLocationQuery); 
                        PreparedStatement movementStmt = conn.prepareStatement(movementQuery)) {

                    for (QuotaItemTbl item : quotaItemTblList) {

                        int containerId = item.getId();
                        double unitPrice = Double.parseDouble(item.getPrice());

                        // ============= Check and lock container =============
                        containerStmt.setInt(1, containerId);

                        Integer locationId = null;

                        try (ResultSet rs = containerStmt.executeQuery()) {

                            if (!rs.next()) {
                                throw new SQLException(
                                        "Container not found: " + item.getContNo()
                                );
                            }

                            String status = rs.getString("status");

//                            if (!"Available".equalsIgnoreCase(status)) {
//                                throw new SQLException(
//                                        "Container " + item.getContNo()
//                                        + " is no longer available!"
//                                );
//                            }

// Select quotation feature does not work with this block.

                            int locId = rs.getInt("location_id");

                            if (!rs.wasNull()) {
                                locationId = locId;
                            }
                        }

                        // ============= Insert sale item =============
                        
                        itemStmt.setInt(1, saleId);
                        itemStmt.setInt(2, containerId);
                        itemStmt.setDouble(3, unitPrice);

                        itemStmt.executeUpdate();

                        updateContainerStmt.setInt(1, containerId);

                        int updated = updateContainerStmt.executeUpdate();

                        if (updated != 1) {
                            throw new SQLException(
                                    "Unable to update container: " + item.getContNo()
                            );
                        }

                        if (locationId != null) {

                            updateLocationStmt.setInt(1, locationId);

                            updateLocationStmt.executeUpdate();
                        }

                        movementStmt.setInt(1, containerId);

                        if (locationId == null) {
                            movementStmt.setNull(2, Types.INTEGER);
                        } else {
                            movementStmt.setInt(2, locationId);
                        }

                        movementStmt.setInt(3, userId);

                        movementStmt.setTimestamp(
                                4,
                                Timestamp.valueOf(LocalDateTime.now())
                        );

                        movementStmt.executeUpdate();
                    }
                }

                if (salePaid > 0) {

                    String paymentQuery = "INSERT INTO customer_payments "
                            + "(sale_id, user_id, amount, payment_method, "
                            + "payment_date, reference_no) "
                            + "VALUES (?, ?, ?, ?, ?, ?)";

                    try (PreparedStatement pstmt = conn.prepareStatement(paymentQuery)) {

                        pstmt.setInt(1, saleId);
                        pstmt.setInt(2, userId);
                        pstmt.setDouble(3, salePaid);
                        pstmt.setString(4, paymentMethodBox.getValue().getName());
                        pstmt.setDate(5, java.sql.Date.valueOf(LocalDate.now()));
                        
                        LocalDateTime dateTime = LocalDateTime.now();
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
                        String refNo = "CUS-"+dateTime.format(formatter);
                        
                        pstmt.setString(6, refNo);

                        pstmt.executeUpdate();
                    }
                }

                conn.commit();
                conn.setAutoCommit(previousAutoCommit);

                Notify.showNotification(
                        "Success",
                        "Sale recorded successfully!"
                );

                cleanFullForm();
                loadContainerTable();

            } catch (Exception e) {

                conn.rollback();
                conn.setAutoCommit(previousAutoCommit);

                e.printStackTrace();

                Notify.showErrorNotification(
                        "Sale Failed","Unable to record sale!"
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();

            Notify.showErrorNotification(
                    "Database Error",
                    "Something went wrong while recording the sale!"
            );
        }
    }


}
