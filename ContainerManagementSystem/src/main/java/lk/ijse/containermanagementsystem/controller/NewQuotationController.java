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
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import javafx.util.StringConverter;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.Container;
import lk.ijse.containermanagementsystem.model.Customer;
import lk.ijse.containermanagementsystem.model.Quotation;
import lk.ijse.containermanagementsystem.model.QuotationItem;
import lk.ijse.containermanagementsystem.model.enums.QuotaStatus;
import lk.ijse.containermanagementsystem.model.table.QuotaContainerTbl;
import lk.ijse.containermanagementsystem.model.table.QuotaItemTbl;

public class NewQuotationController implements Initializable {

    Connection conn;
    
    private final String QNO_REGEX = "^Q-[0-9]{5}$";
    private final String PRICE_REGEX = "^(?!0+(\\.0{1,2})?$)[0-9]+(\\.[0-9]{1,2})?$";

    private double totalAmount = 0.0;

    private List<QuotaItemTbl> quotaItemTblList = new ArrayList<>();
    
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
        issueDateText.setText(LocalDate.now().toString());
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        validDate.setConverter(new StringConverter<LocalDate>() {

            @Override
            public String toString(LocalDate date) {
                return date != null ? formatter.format(date) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                if (string == null || string.isBlank()) {
                    return null;
                }
                return LocalDate.parse(string, formatter);
            }
        });
    }
    
    @FXML
    private Button backBtn;

    @FXML
    private AnchorPane subPane;

    @FXML
    void clickBackBtn(ActionEvent event) throws IOException {
        loadFxml("Quotation");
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
    private Button addItemBtn;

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
    private TableView<QuotaItemTbl> quotaItemTable;
    
    @FXML
    private TableColumn<QuotaItemTbl, String> colCategory;

    @FXML
    private TableColumn<QuotaItemTbl, String> colContainerNo;

    @FXML
    private TableColumn<QuotaItemTbl, Integer> colNo;

    @FXML
    private TableColumn<QuotaItemTbl, String> colPrice;

    @FXML
    private ComboBox<Customer> customerComboBox;

    @FXML
    private TextField issueDateText;

    @FXML
    private Text itemNumberText;

    @FXML
    private TextField qNoText;

    @FXML
    private Text totalText;

    @FXML
    private DatePicker validDate;
    
    @FXML
    private Button saveQuotaBtn;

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

        totalAmount += price;

        totalText.setText(String.format("%.2f", totalAmount));

        itemNumberText.setText(String.valueOf(quotaItemTblList.size()));
    }
    

    @FXML
    void clickCancelBtn(ActionEvent event) {
         cleanFullQuotationForm();
    }
    
    private void cleanFullQuotationForm() {

        quotaItemTblList.clear();
        loadQuotaItemTable();
        totalAmount = 0.0;
        totalText.setText("0.00");
        itemNumberText.setText("0");
        customerComboBox.getSelectionModel().clearSelection();
        qNoText.clear();
        validDate.setValue(null);
        loadContainerTable();
    }
    
    
    @FXML
    void clickSaveQuotaBtn(ActionEvent event) {

        String qNo = null;
        int customerId = 0;
        int userId = 0;

        LocalDate quotationDate = LocalDate.now();
        LocalDate validUntil = null;

        String status = QuotaStatus.DRAFT.getName();

        double totalAmount = 0.0;

        List<QuotationItem> quotationItemList = new ArrayList<>();

        try {

            qNo = qNoText.getText();
            customerId = customerComboBox.getSelectionModel().getSelectedItem().getCustomerId();
            userId = LoginController.loginUser.getUserId();
            validUntil = validDate.getValue();
            totalAmount = Double.parseDouble(totalText.getText());

        } catch (Exception e) {

            Notify.showErrorNotification("Error", "Please fill all fields!");
            return;
        }

        if (!qNo.matches(QNO_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid quotation number!");
        } else if (customerId == 0) {
            Notify.showErrorNotification("Error", "Invalid customer!");
        } else if (userId == 0) {
            Notify.showErrorNotification("Error", "Invalid user!");
        } else if (validUntil == null || validUntil.isBefore(quotationDate)) {
            Notify.showErrorNotification("Error", "Invalid validity date!");
        } else if (totalAmount <= 0) {
            Notify.showErrorNotification("Error", "Invalid quotation amount!");
        } else if (quotaItemTblList.isEmpty()) {
            Notify.showErrorNotification("Error", "Empty quotation!");
        } else {

            Quotation quotation = new Quotation(
                    0,
                    qNo,
                    customerId,
                    userId,
                    quotationDate,
                    validUntil,
                    status,
                    totalAmount
            );

            for (QuotaItemTbl item : quotaItemTblList) {
                QuotationItem quotationItem = new QuotationItem();
                quotationItem.setContainerId(item.getId());
                quotationItem.setUnitPrice(Double.parseDouble(item.getPrice()));
                quotationItemList.add(quotationItem);
            }

            quotation.setQuotationItemList(quotationItemList);

            placeQuotation(quotation);

        }
    }
    
    public void placeQuotation(Quotation quotation) {

        Connection conn = null;

        int quotationId = 0;

        try {

            conn = DBConnection.getInstance().getConnection();

            conn.setAutoCommit(false);

            String query = "INSERT INTO quotations ("
                    + "quotation_no, "
                    + "customer_id, "
                    + "user_id, "
                    + "quotation_date, "
                    + "valid_until, "
                    + "status, "
                    + "total_amount"
                    + ") "
                    + "VALUES(?,?,?,?,?,?,?)";

            PreparedStatement pstmt = conn.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);

            pstmt.setString(1, quotation.getqNo());
            pstmt.setInt(2, quotation.getCustomerId());
            pstmt.setInt(3, quotation.getUserId());
            pstmt.setObject(4, quotation.getQuotationDate());
            pstmt.setObject(5, quotation.getValidUntil());
            pstmt.setString(6, quotation.getStatus());
            pstmt.setDouble(7, quotation.getTotalAmount());

            int result = pstmt.executeUpdate();

            if (result > 0) {

                ResultSet rs = pstmt.getGeneratedKeys();

                if (rs.next()) {

                    quotationId = rs.getInt(1);

                    if (quotationId != 0) {
                        quotation.setQuotationId(quotationId);
                        addQuotationDetails(conn, quotation);
                    } else {
                        throw new SQLException("Something went wrong!");
                    }

                } else {
                    throw new SQLException("Something went wrong!");
                }
            } else {
                throw new SQLException("Something went wrong!");
            }
            conn.commit();
            Notify.showNotification("Success","Quotation created successfully!");

            cleanFullQuotationForm();

        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            Notify.showErrorNotification("Error","Something went wrong!");
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    public void addQuotationDetails(Connection conn, Quotation quotation) throws SQLException {

        String query = "INSERT INTO quotation_items ("
                + "quotation_id, "
                + "container_id, "
                + "unit_price"
                + ") "
                + "VALUES(?,?,?)";
        
        String updateQuery = "UPDATE containers "
                + "SET status = 'Reserved' "
                + "WHERE container_id = ? AND status = 'Available'";
        
        
        PreparedStatement pstmt = conn.prepareStatement(query);
        PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
        
        for (QuotationItem item : quotation.getQuotationItemList()) {

            pstmt.setInt(1, quotation.getQuotationId());
            pstmt.setInt(2, item.getContainerId());
            pstmt.setDouble(3, item.getUnitPrice());
            int result = pstmt.executeUpdate();

            if (result <= 0) {
                throw new SQLException("Failed to insert quotation item!");
            }
            
            updateStmt.setInt(1, item.getContainerId());

            int updateResult = updateStmt.executeUpdate();

            if (updateResult <= 0) {
                throw new SQLException("Failed to reserve container ID: " + item.getContainerId());
            }
        }
        pstmt.close();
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

        quotaItemTable.setItems(obList);
    }
}    
