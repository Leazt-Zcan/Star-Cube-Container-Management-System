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
import javafx.scene.control.DatePicker;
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
import lk.ijse.containermanagementsystem.model.table.QuotaContainerTbl;
import lk.ijse.containermanagementsystem.model.table.QuotaItemTbl;

public class NewSaleController implements Initializable {

    Connection conn;
    private List<QuotaItemTbl> quotaItemTblList = new ArrayList<>();
    private final String INVNO_REGEX = "^INV-[0-9]{5}$";
    private final String PRICE_REGEX = "^[0-9]+(\\\\.[0-9]{1,2})?$";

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
    void clickSaveSaleBtn(ActionEvent event) {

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
}
