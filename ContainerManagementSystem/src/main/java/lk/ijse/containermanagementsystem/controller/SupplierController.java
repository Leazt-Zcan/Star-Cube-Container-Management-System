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
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.Supplier;
import lk.ijse.containermanagementsystem.model.table.PurchaseHistoryTbl;
import lk.ijse.containermanagementsystem.model.table.SupplierTbl;

public class SupplierController implements Initializable {

    private final String SUPPLIER_CONTACT_REGEX = "^[A-Za-z]+(?:\\s+[A-Za-z]+)*$";
    private final String SUPPLIER_PHONE_REGEX = "^(?:(?:\\+94|0094|94)[\\s.-]?(?:0)?[1-9]\\d{8}|0(?:[1-9]\\d{8}))$";
    private final String SUPPLIER_EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private final String SUPPLIER_ADDRESS_REGEX = "^[A-Za-z0-9,\\/\\\\]+$";
    private final String SUPPLIER_NAME_REGEX = "^[\\p{L}\\p{N}][\\p{L}\\p{N} .,&'()\\-]{1,98}[\\p{L}\\p{N})]$";
    private final String SUPPLIER_SEARCH_REGEX = "^[\\p{L}\\p{N}][\\p{L}\\p{N} .,&'()\\-]*$";
    private final String SUPPLIER_COUNTRY_REGEX = "^[\\p{L}][\\p{L} .,'()\\-]{1,58}$";
    private final String SUPPLIER_ID_REGEX = "^[0-9]+$";

    private SupplierTbl selectedSupplier = null;

    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colSupplier.setCellValueFactory(new PropertyValueFactory<>("supplier"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contactPerson"));
        colCountry.setCellValueFactory(new PropertyValueFactory<>("country"));
        
        colPo.setCellValueFactory(new PropertyValueFactory<>("poNo"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colPaid.setCellValueFactory(new PropertyValueFactory<>("paid"));

        loadSupplierTable();
    }
    
    
    //========================= Supplier Table =========================
    
    @FXML
    private TableView<SupplierTbl> supplierTable;
    
    @FXML
    private TableColumn<SupplierTbl, String> colContact;

    @FXML
    private TableColumn<SupplierTbl, String> colCountry;
    
    @FXML
    private TableColumn<SupplierTbl, String> colEmail;

    @FXML
    private TableColumn<SupplierTbl, String> colId;
    
    @FXML
    private TableColumn<SupplierTbl, String> colPhone;
    
    @FXML
    private TableColumn<SupplierTbl, String> colSupplier;
    
    //========================= Purchase History Table =========================

    @FXML
    private TableView<PurchaseHistoryTbl> purchaseHistoryTable;
    
    @FXML
    private TableColumn<PurchaseHistoryTbl, String> colDate;

    @FXML
    private TableColumn<PurchaseHistoryTbl, String> colPaid;
    
    @FXML
    private TableColumn<PurchaseHistoryTbl, String> colPo;

    @FXML
    private TableColumn<PurchaseHistoryTbl, String> colStatus;

    @FXML
    private TableColumn<PurchaseHistoryTbl, String> colTotal;
    
    @FXML
    private TextField searchSupplierText;
        
    @FXML
    private Button supplierAddBtn;

    @FXML
    private TextField supplierAddressText;

    @FXML
    private TextField supplierContactNameText;

    @FXML
    private TextField supplierCountryText;

    @FXML
    private Button supplierDeleteBtn;

    @FXML
    private TextField supplierEmailText;

    @FXML
    private TextField supplierNameText;

    @FXML
    private TextField supplierPhoneText;
    
    @FXML
    private Button supplierUpdateBtn;
    
    @FXML
    private Button clearFieldsBtn;
    
    //========================= Search Supplier =========================
    
    public void searchSupplier() {
        List<Supplier> supList = new ArrayList<Supplier>();
        String search = searchSupplierText.getText();

        if (search.matches(SUPPLIER_ID_REGEX)) {
            try {

                conn = DBConnection.getInstance().getConnection();

                String query = "SELECT * FROM suppliers WHERE supplier_id=?";

                PreparedStatement pstmt = conn.prepareStatement(query);

                pstmt.setString(1, search);

                ResultSet result = pstmt.executeQuery();

                while (result.next()) {

                    int id = Integer.parseInt(result.getString("supplier_id"));
                    String name = result.getString("supplier_name");
                    String contact = result.getString("contact_person");
                    String email = result.getString("email");
                    String phone = result.getString("phone");
                    String address = result.getString("address");
                    String country = result.getString("country");

                    Supplier sup = new Supplier(
                            id, name, contact, email, phone, address, country
                    );
                    supList.add(sup);
                }

                loadSpecificSupplierTable(supList);

                pstmt.close();

            } catch (SQLException e) {
                e.printStackTrace();
                Notify.showErrorNotification("Error", "Something went wrong");
            }

        } else if (search.matches(SUPPLIER_SEARCH_REGEX)) {
            try {

                conn = DBConnection.getInstance().getConnection();

                String query = "SELECT * FROM suppliers WHERE supplier_name LIKE ?";

                PreparedStatement pstmt = conn.prepareStatement(query);

                pstmt.setString(1, "%" + search + "%");

                ResultSet result = pstmt.executeQuery();

                while (result.next()) {

                    int id = Integer.parseInt(result.getString("supplier_id"));
                    String name = result.getString("supplier_name");
                    String contact = result.getString("contact_person");
                    String email = result.getString("email");
                    String phone = result.getString("phone");
                    String address = result.getString("address");
                    String country = result.getString("country");

                    Supplier sup = new Supplier(
                            id, name, contact, email, phone, address, country
                    );
                    supList.add(sup);
                }

                loadSpecificSupplierTable(supList);

                pstmt.close();

            } catch (SQLException e) {
                e.printStackTrace();
                Notify.showErrorNotification("Error", "Something went wrong");
            }
        } else if (search.isEmpty()) {
            loadSupplierTable();
        }
    }

    @FXML
    void typeSearchSupplier(KeyEvent event) {
        searchSupplier();
    }
    
    //========================= Add Supplier =========================
    
    public void addSupplier(Supplier sup) {
        selectedSupplier = null;

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "INSERT INTO "
                    + "suppliers(supplier_name, contact_person, email, phone, address, country) "
                    + "VALUES(?,?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, sup.getSupplierName());
            pstmt.setString(2, sup.getContactPerson());
            pstmt.setString(3, sup.getEmail());
            pstmt.setString(4, sup.getPhone());
            pstmt.setString(5, sup.getAddress());
            pstmt.setString(6, sup.getCountry());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "Supplier Saved Successfully!");
                loadSupplierTable();
            } else {
                Notify.showErrorNotification("Error", "Something went wrong!");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

    }

    @FXML
    void clickSupplierAddBtn(ActionEvent event) {
        String supName = supplierNameText.getText().trim();
        String supContact = supplierContactNameText.getText().trim();
        String supPhone = supplierPhoneText.getText().trim();
        String supEmail = supplierEmailText.getText().trim();
        String supAddress = supplierAddressText.getText().trim();
        String supCountry = supplierCountryText.getText().trim();

        if (!supName.matches(SUPPLIER_NAME_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Name!");
        } else if (!supContact.matches(SUPPLIER_CONTACT_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Contact Person Name!");
        } else if (!supPhone.matches(SUPPLIER_PHONE_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Phone!");
        } else if (!supEmail.matches(SUPPLIER_EMAIL_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Email!");
        } else if (!supAddress.matches(SUPPLIER_ADDRESS_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Address!");
        } else if (!supCountry.matches(SUPPLIER_COUNTRY_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Country!");
        } else {
            Supplier supplierModel = new Supplier(0, supName, supContact, supEmail, supPhone, supAddress, supCountry);
            addSupplier(supplierModel);
            cleanFields();
        }
    }

    
    //========================= Update Supplier =========================

    public void updateSupplier(Supplier sup) {
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "UPDATE suppliers SET "
                    + "supplier_name=?, contact_person=?, email=?, phone=?, address=?, country=? "
                    + "WHERE supplier_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, sup.getSupplierName());
            pstmt.setString(2, sup.getContactPerson());
            pstmt.setString(3, sup.getEmail());
            pstmt.setString(4, sup.getPhone());
            pstmt.setString(5, sup.getAddress());
            pstmt.setString(6, sup.getCountry());
            pstmt.setInt(7, sup.getSupplierId());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "Supplier Updated Successfully!");
                loadSupplierTable();
            } else {
                Notify.showErrorNotification("Error", "Something went wrong");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong");
        }

    }

    @FXML
    void clickSupplierUpdateBtn(ActionEvent event) {
        if(selectedSupplier == null){
            Notify.showErrorNotification("Error", "Please select a valid supplier.");
            return;
        }
        
        int supId = Integer.parseInt(selectedSupplier.getId());
        String supName = supplierNameText.getText().trim();
        String supContact = supplierContactNameText.getText().trim();
        String supPhone = supplierPhoneText.getText().trim();
        String supEmail = supplierEmailText.getText().trim();
        String supAddress = supplierAddressText.getText().trim();
        String supCountry = supplierCountryText.getText().trim();

        if (!supName.matches(SUPPLIER_NAME_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Name!");
        } else if (!supContact.matches(SUPPLIER_CONTACT_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Contact Person Name!");
        } else if (!supPhone.matches(SUPPLIER_PHONE_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Phone!");
        } else if (!supEmail.matches(SUPPLIER_EMAIL_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Email!");
        } else if (!supAddress.matches(SUPPLIER_ADDRESS_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Address!");
        } else if (!supCountry.matches(SUPPLIER_COUNTRY_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Supplier Country!");
        } else {
            Supplier supplierModel = new Supplier(supId, supName, supContact, supEmail, supPhone, supAddress, supCountry);
            updateSupplier(supplierModel);
            cleanFields();
            selectedSupplier = null;
        }
    }
    
    //========================= Delete Supplier =========================

    public void deleteSupplier(String id) {
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "DELETE FROM suppliers WHERE supplier_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, id);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "Supplier Deleted Successfully!");
            } else {
                Notify.showErrorNotification("Error", "Something went wrong");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong");
        }

    }
    
    @FXML
    void clickSupplierDeleteBtn(ActionEvent event) {
        if(selectedSupplier == null){
            Notify.showErrorNotification("Error", "Please select a valid supplier.");
            return;
        }
        
        String supID = selectedSupplier.getId();

        if (!supID.matches(SUPPLIER_ID_REGEX)) {
            Notify.showErrorNotification("Error", "Something went wrong");
        } else {
            deleteSupplier(supID);
            cleanFields();
            selectedSupplier = null;
            loadSupplierTable();
        }
    }
    
    //========================= Load Supplier Table =========================
    
    private void loadSpecificSupplierTable(List<Supplier> supList) {
        List<SupplierTbl> supTblList = new ArrayList<SupplierTbl>();

        for (Supplier c : supList) {
            SupplierTbl supTbl = new SupplierTbl(
                    String.valueOf(c.getSupplierId()),
                    c.getSupplierName(),
                    c.getContactPerson(),
                    c.getPhone(),
                    c.getEmail(),
                    c.getCountry(),
                    c.getAddress()
            );
            supTblList.add(supTbl);
        }

        ObservableList<SupplierTbl> obList = FXCollections.observableArrayList(supTblList);
        supplierTable.setItems(obList);
    }

    private void loadSupplierTable() {
        List<Supplier> supList = getAllSuppliers();

        List<SupplierTbl> supTblList = new ArrayList<SupplierTbl>();

        for (Supplier c : supList) {
            SupplierTbl supTbl = new SupplierTbl(
                    String.valueOf(c.getSupplierId()),
                    c.getSupplierName(),
                    c.getContactPerson(),
                    c.getPhone(),
                    c.getEmail(),
                    c.getCountry(),
                    c.getAddress()
            );
            supTblList.add(supTbl);
        }

        ObservableList<SupplierTbl> obList = FXCollections.observableArrayList(supTblList);
        supplierTable.setItems(obList);
    }

    public List<Supplier> getAllSuppliers() {

        List<Supplier> supList = new ArrayList<Supplier>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM suppliers";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("supplier_id"));
                String name = result.getString("supplier_name");
                String contact = result.getString("contact_person");
                String email = result.getString("email");
                String phone = result.getString("phone");
                String address = result.getString("address");
                String country = result.getString("country");

                Supplier sup = new Supplier(
                        id, name, contact, email, phone, address, country
                );
                supList.add(sup);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error","Something went wrong!");
        }

        return supList;

    }

    @FXML
    void clickGetSupplierInfo(MouseEvent event) {
        selectedSupplier = supplierTable.getSelectionModel().getSelectedItem();

        if (selectedSupplier == null) {
            return;
        }

        supplierNameText.setText(selectedSupplier.getSupplier());
        supplierPhoneText.setText(selectedSupplier.getPhone());
        supplierEmailText.setText(selectedSupplier.getEmail());
        supplierAddressText.setText(selectedSupplier.getAddress());
        supplierContactNameText.setText(selectedSupplier.getContactPerson());
        supplierCountryText.setText(selectedSupplier.getCountry());

        int supplierId = Integer.parseInt(selectedSupplier.getId());

        loadPurchaseHistory(supplierId);
    }

    //========================= Reset =========================
    
    private void cleanFields() {
        supplierNameText.setText("");
        supplierPhoneText.setText("");
        supplierEmailText.setText("");
        supplierAddressText.setText("");
        supplierContactNameText.setText("");
        supplierCountryText.setText("");
        purchaseHistoryTable.getItems().clear();
    }
    
    @FXML
    void clickClearFields(ActionEvent event) {
        cleanFields();
        if(selectedSupplier != null){
            selectedSupplier = null;
        }
        supplierTable.getSelectionModel().clearSelection();
    }   
    
    //========================= Load Purchase History =========================
    public void loadPurchaseHistory(int supplierId) {

        List<PurchaseHistoryTbl> purchaseList = new ArrayList<>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT po.po_no, po.order_date, po.status, "
                    + "po.total_amount, "
                    + "COALESCE(SUM(sp.amount), 0) AS paid_amount "
                    + "FROM purchase_orders po "
                    + "LEFT JOIN supplier_payments sp ON po.po_id = sp.po_id "
                    + "WHERE po.supplier_id=? "
                    + "GROUP BY po.po_id, po.po_no, po.order_date, "
                    + "po.status, po.total_amount "
                    + "ORDER BY po.order_date DESC, po.po_id DESC";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, supplierId);

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {

                String poNo = result.getString("po_no");
                String date = result.getString("order_date");
                String status = result.getString("status");
                String total = String.format("%.2f",
                        result.getBigDecimal("total_amount"));
                String paid = String.format("%.2f",
                        result.getBigDecimal("paid_amount"));

                PurchaseHistoryTbl purchase = new PurchaseHistoryTbl(
                        poNo,
                        date,
                        status,
                        total,
                        paid
                );

                purchaseList.add(purchase);
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Failed to load purchase history!");
        }

        ObservableList<PurchaseHistoryTbl> obList
                = FXCollections.observableArrayList(purchaseList);

        purchaseHistoryTable.setItems(obList);
    }
}
