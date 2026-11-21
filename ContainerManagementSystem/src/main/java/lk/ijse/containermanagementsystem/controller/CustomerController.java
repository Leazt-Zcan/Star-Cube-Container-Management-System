package lk.ijse.containermanagementsystem.controller;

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
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.Customer;
import lk.ijse.containermanagementsystem.model.table.CustomerTbl;
import org.controlsfx.control.Notifications;

public class CustomerController implements Initializable{

    private final String CUSTOMER_NAME_REGEX = "^[A-Za-z]+(?:\\s+[A-Za-z]+)*$";
    private final String CUSTOMER_PHONE_REGEX = "^(?:(?:\\+94|0094|94)[\\s.-]?(?:0)?[1-9]\\d{8}|0(?:[1-9]\\d{8}))$";
    private final String CUSTOMER_EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private final String CUSTOMER_ADDRESS_REGEX = "^[A-Za-z0-9,\\/\\\\]+$";
    private final String CUSTOMER_COMPANY_REGEX = "^[\\p{L}\\p{N}][\\p{L}\\p{N} .,&'()\\-]{1,98}[\\p{L}\\p{N})]$";
    private final String CUSTOMER_COUNTRY_REGEX = "^[\\p{L}][\\p{L} .,'()\\-]{1,58}$";
    private final String CUSTOMER_ID_REGEX = "^[0-9]+$";
    
    private CustomerTbl selectedCustomer = null;
    
    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colCompany.setCellValueFactory(new PropertyValueFactory<>("company"));
        colCountry.setCellValueFactory(new PropertyValueFactory<>("country"));

        loadCustomerTable();
    }
    
// ================== Customer Table ==================
    
    @FXML
    private TableView<CustomerTbl> customerTable;

    @FXML
    private TableColumn<CustomerTbl, String> colCompany;

    @FXML
    private TableColumn<CustomerTbl, String> colCountry;

    @FXML
    private TableColumn<CustomerTbl, String> colEmail;

    @FXML
    private TableColumn<CustomerTbl, String> colId;

    @FXML
    private TableColumn<CustomerTbl, String> colName;

    @FXML
    private TableColumn<CustomerTbl, String> colPhone;
    
// ================== Quotation History Table ==================

    @FXML
    private TableView<?> quotaHistoryTable;
    
    @FXML
    private TableColumn<?, ?> colQuotaDate;

    @FXML
    private TableColumn<?, ?> colQuotaStatus;
    
// ================== Sales History Table ==================

    @FXML
    private TableView<?> salesHistoryTable;
    
    @FXML
    private TableColumn<?, ?> colSaleInvoice;

    @FXML
    private TableColumn<?, ?> colSaleTotal;
    
// ================== Payments History Table ==================    
    
    @FXML
    private TableView<?> paymentsHistoryTable;
    
    @FXML
    private TableColumn<?, ?> colPayAmount;

    @FXML
    private TableColumn<?, ?> colPayDate;

    @FXML
    private Button customerAddBtn;

    @FXML
    private TextField customerAddressText;

    @FXML
    private TextField customerCompanyText;

    @FXML
    private TextField customerCountryText;

    @FXML
    private Button customerDeleteBtn;

    @FXML
    private TextField customerEmailtext;

    @FXML
    private TextField customerNameText;

    @FXML
    private TextField customerPhoneText;

    @FXML
    private TextField customerSearchText;

    @FXML
    private Button customerUpdateBtn;
    
    @FXML
    private Button clearBtn;

// ================== Add Customer ==================  
    
    public void addCustomer(Customer cus) {
        selectedCustomer = null;
        
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "INSERT INTO "
                    + "customers(customer_name, company_name, email, phone, address, country) "
                    + "VALUES(?,?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, cus.getCustomerName());
            pstmt.setString(2, cus.getCompanyName());
            pstmt.setString(3, cus.getEmail());
            pstmt.setString(4, cus.getPhone());
            pstmt.setString(5, cus.getAddress());
            pstmt.setString(6, cus.getCountry());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                showNotification("Success", "Customer Saved Successfully!");
                loadCustomerTable();
            } else {
                showErrorNotification("Error", "Something went wrong!");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            showErrorNotification("Error", "Something went wrong!");
        }

    }
    
    @FXML
    void clickCustomerAddBtn(ActionEvent event) {
        String cusName = customerNameText.getText().trim();
        String cusCompany = customerCompanyText.getText().trim();
        String cusPhone = customerPhoneText.getText().trim();
        String cusEmail = customerEmailtext.getText().trim();
        String cusAddress = customerAddressText.getText().trim();
        String cusCountry = customerCountryText.getText().trim();

        if (!cusName.matches(CUSTOMER_NAME_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Name!");
        } else if (!cusCompany.matches(CUSTOMER_COMPANY_REGEX)) {
            showErrorNotification("Error", "Invalid Company Name!");
        } else if (!cusPhone.matches(CUSTOMER_PHONE_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Phone!");
        } else if (!cusEmail.matches(CUSTOMER_EMAIL_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Email!");
        } else if (!cusAddress.matches(CUSTOMER_ADDRESS_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Address!");
        } else if (!cusCountry.matches(CUSTOMER_COUNTRY_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Country!");
        } else {
            Customer customerModel = new Customer(0, cusName, cusCompany, cusEmail, cusPhone, cusAddress, cusCountry);
            addCustomer(customerModel);
            cleanFields();
        }
    }
    
// ================== Update Customer ==================   
    
    public void updateCustomer(Customer cus) {
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "UPDATE customers SET "
                    + "customer_name=?, company_name=?, email=?, phone=?, address=?, country=? "
                    + "WHERE customer_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, cus.getCustomerName());
            pstmt.setString(2, cus.getCompanyName());
            pstmt.setString(3, cus.getEmail());
            pstmt.setString(4, cus.getPhone());
            pstmt.setString(5, cus.getAddress());
            pstmt.setString(6, cus.getCountry());
            pstmt.setInt(7, cus.getCustomerId());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                showNotification("Success", "Customer Updated Successfully!");
                loadCustomerTable();
            } else {
                showErrorNotification("Error", "Something went wrong");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            showErrorNotification("Error", "Something went wrong");
        }

    }
    
    @FXML
    void clickCustomerUpdateBtn(ActionEvent event) {
        if (selectedCustomer == null) {
            showErrorNotification("Error", "Please select a valid customer.");
            return;
        }
        
        int cusId = Integer.parseInt(selectedCustomer.getId());
        String cusName = customerNameText.getText().trim();
        String cusCompany = customerCompanyText.getText().trim();
        String cusPhone = customerPhoneText.getText().trim();
        String cusEmail = customerEmailtext.getText().trim();
        String cusAddress = customerAddressText.getText().trim();
        String cusCountry = customerCountryText.getText().trim();

        if (!cusName.matches(CUSTOMER_NAME_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Name!");
        } else if (!cusCompany.matches(CUSTOMER_COMPANY_REGEX)) {
            showErrorNotification("Error", "Invalid Company Name!");
        } else if (!cusPhone.matches(CUSTOMER_PHONE_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Phone!");
        } else if (!cusEmail.matches(CUSTOMER_EMAIL_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Email!");
        } else if (!cusAddress.matches(CUSTOMER_ADDRESS_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Address!");
        } else if (!cusCountry.matches(CUSTOMER_COUNTRY_REGEX)) {
            showErrorNotification("Error", "Invalid Customer Country!");
        } else {
            Customer customerModel = new Customer(cusId, cusName, cusCompany, cusEmail, cusPhone, cusAddress, cusCountry);
            updateCustomer(customerModel);
            cleanFields();
            selectedCustomer = null;
        }
    }
// ================== Delete Customer ==================  
    
    public void deleteCustomer(String id) {
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "DELETE FROM customers WHERE customer_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, id);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                showNotification("Success", "Customer Deleted Successfully!");
            } else {
                showErrorNotification("Error", "Something went wrong");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            showErrorNotification("Error", "Something went wrong");
        }

    }
    
    @FXML
    void clickCustomerDeleteBtn(ActionEvent event) {
        if (selectedCustomer == null) {
            showErrorNotification("Error", "Please select a valid customer.");
            return;
        }
        
        String cusID = selectedCustomer.getId();

        if (!cusID.matches(CUSTOMER_ID_REGEX)) {
            showErrorNotification("Error", "Something went wrong");
        } else {
            deleteCustomer(cusID);
            cleanFields();
            selectedCustomer = null;
            loadCustomerTable();
        }
    }

// ================== Search Customer ==================  
    
    public void searchCustomer(){
        List<Customer> cusList = new ArrayList<Customer>();
        String search = customerSearchText.getText();
        
        if(search.matches(CUSTOMER_ID_REGEX)){
            try {

                conn = DBConnection.getInstance().getConnection();

                String query = "SELECT * FROM customers WHERE customer_id=?";

                PreparedStatement pstmt = conn.prepareStatement(query);

                pstmt.setString(1, search);

                ResultSet result = pstmt.executeQuery();

                while (result.next()) {

                    int id = Integer.parseInt(result.getString("customer_id"));
                    String name = result.getString("customer_name");
                    String company = result.getString("company_name");
                    String email = result.getString("email");
                    String phone = result.getString("phone");
                    String address = result.getString("address");
                    String country = result.getString("country");

                    Customer cus = new Customer(
                            id, name, company, email, phone, address, country
                    );
                    cusList.add(cus);
                }
                
                loadSpecificCustomerTable(cusList);

                pstmt.close();

            } catch (SQLException e) {
                e.printStackTrace();
                showErrorNotification("Error", "Something went wrong");
            }
            
        } else if (search.matches(CUSTOMER_NAME_REGEX)) {
            try {
                
                conn = DBConnection.getInstance().getConnection();

                String query = "SELECT * FROM customers WHERE customer_name LIKE ?";

                PreparedStatement pstmt = conn.prepareStatement(query);

                pstmt.setString(1, "%"+search+"%");

                ResultSet result = pstmt.executeQuery();

                while (result.next()) {

                    int id = Integer.parseInt(result.getString("customer_id"));
                    String name = result.getString("customer_name");
                    String company = result.getString("company_name");
                    String email = result.getString("email");
                    String phone = result.getString("phone");
                    String address = result.getString("address");
                    String country = result.getString("country");

                    Customer cus = new Customer(
                            id, name, company, email, phone, address, country
                    );
                    cusList.add(cus);
                }

                loadSpecificCustomerTable(cusList);

                pstmt.close();

            } catch (SQLException e) {
                e.printStackTrace();
                showErrorNotification("Error", "Something went wrong");
            }
        } else if (search.isEmpty()) {
            loadCustomerTable();
        }
    }
    
    @FXML
    void typeSearchCustomer(KeyEvent event) {
        searchCustomer();
    }
    
// ================== Reset ==================
    
    @FXML
    void clickClearBtn(ActionEvent event) {
        cleanFields();
        if(selectedCustomer != null){
            selectedCustomer = null;
        };
    }

    private void cleanFields() {
        customerNameText.setText("");
        customerPhoneText.setText("");
        customerEmailtext.setText("");
        customerAddressText.setText("");
        customerCompanyText.setText("");
        customerCountryText.setText("");
    }
    
// ================== Load Customer Table ==================        
    
    private void loadSpecificCustomerTable(List<Customer> cusList){
        List<CustomerTbl> cusTblList = new ArrayList<CustomerTbl>();

        for (Customer c : cusList) {
            CustomerTbl cusTbl = new CustomerTbl(
                    String.valueOf(c.getCustomerId()),
                    c.getCustomerName(),
                    c.getCompanyName(),
                    c.getPhone(),
                    c.getEmail(),
                    c.getCountry(),
                    c.getAddress()
            );
            cusTblList.add(cusTbl);
        }

        ObservableList<CustomerTbl> obList = FXCollections.observableArrayList(cusTblList);
        customerTable.setItems(obList);
    }
    
    private void loadCustomerTable() {
        List<Customer> cusList = getAllCustomers();

        List<CustomerTbl> cusTblList = new ArrayList<CustomerTbl>();

        for (Customer c : cusList) {
            CustomerTbl cusTbl = new CustomerTbl(
                    String.valueOf(c.getCustomerId()),
                    c.getCustomerName(),
                    c.getCompanyName(),
                    c.getPhone(),
                    c.getEmail(),
                    c.getCountry(),
                    c.getAddress()
            );
            cusTblList.add(cusTbl);
        }

        ObservableList<CustomerTbl> obList = FXCollections.observableArrayList(cusTblList);
        customerTable.setItems(obList);
    }

    public List<Customer> getAllCustomers() {

        List<Customer> cusList = new ArrayList<Customer>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM customers";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("customer_id"));
                String name = result.getString("customer_name");
                String company = result.getString("company_name");
                String email = result.getString("email");
                String phone = result.getString("phone");
                String address = result.getString("address");
                String country = result.getString("country");

                Customer cus = new Customer(
                        id, name, company, email, phone, address, country
                );
                cusList.add(cus);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            showErrorNotification("Error", "Something went wrong");
        }

        return cusList;

    }
    
    @FXML
    void clickGetCustomerInfo(MouseEvent event) {
        selectedCustomer = customerTable.getSelectionModel().getSelectedItem();
        customerNameText.setText(selectedCustomer.getName());
        customerPhoneText.setText(selectedCustomer.getPhone());
        customerEmailtext.setText(selectedCustomer.getEmail());
        customerAddressText.setText(selectedCustomer.getAddress());
        customerCompanyText.setText(selectedCustomer.getCompany());
        customerCountryText.setText(selectedCustomer.getCountry());
    }
    
    public static void showErrorNotification(String title, String text) {
        Notifications notificationTest = Notifications.create();
        notificationTest.position(Pos.BASELINE_RIGHT);
        notificationTest.title(title);
        notificationTest.text(text);
        notificationTest.showError();
    }
    
    public static void showNotification(String title, String text) {
        Notifications notificationTest = Notifications.create();
        notificationTest.position(Pos.BASELINE_RIGHT);        
        notificationTest.title(title);
        notificationTest.text(text);
        notificationTest.showInformation();
    }
}
