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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.Quotation;
import lk.ijse.containermanagementsystem.model.enums.ContainerStatus;
import lk.ijse.containermanagementsystem.model.enums.QuotaStatus;
import lk.ijse.containermanagementsystem.model.table.QuotationTbl;

public class QuotationController implements Initializable {
    
    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colQNo.setCellValueFactory(new PropertyValueFactory<>("quotaNo"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customer"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colValidDate.setCellValueFactory(new PropertyValueFactory<>("validDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        loadQuotationTable();
    }
    
    @FXML
    private Button newQuotaBtn;

    @FXML
    private AnchorPane subPane;

    @FXML
    void clickNewQuotaBtn(ActionEvent event) throws IOException {
        loadFxml("NewQuotation");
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
    
    @FXML
    private TableColumn<QuotationTbl, String> colAmount;

    @FXML
    private TableColumn<QuotationTbl, String> colCustomer;

    @FXML
    private TableColumn<QuotationTbl, String> colDate;

    @FXML
    private TableColumn<QuotationTbl, String> colQNo;

    @FXML
    private TableColumn<QuotationTbl, String> colStatus;

    @FXML
    private TableColumn<QuotationTbl, String> colValidDate;
    
    @FXML
    private TableView<QuotationTbl> quotationTbl;
    
    public void loadQuotationTable() {

        List<Quotation> quotationList = getAllQuotations();

        List<QuotationTbl> quotationTblList = new ArrayList<>();

        for (Quotation q : quotationList) {

            LocalDate date = q.getQuotationDate();
            LocalDate validDate = q.getValidUntil();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            String dateStr = date.format(formatter);
            String validDateStr = validDate.format(formatter);

            QuotationTbl qTbl = new QuotationTbl(
                    q.getqNo(),
                    getCustomerName(q.getCustomerId()),
                    dateStr,
                    validDateStr,
                    q.getStatus(),
                    String.valueOf(q.getTotalAmount())
            );

            quotationTblList.add(qTbl);
        }

        ObservableList<QuotationTbl> obList = FXCollections.observableArrayList(quotationTblList);

        quotationTbl.setItems(obList);
    }
    
    public List<Quotation> getAllQuotations() {

        List<Quotation> quotationList = new ArrayList<>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM quotations ORDER BY quotation_id DESC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {

                int quotationId = result.getInt("quotation_id");
                String quotationNo = result.getString("quotation_no");
                int customerId = result.getInt("customer_id");
                int userId = result.getInt("user_id");

                LocalDate quotationDate = result.getObject("quotation_date", LocalDate.class);

                LocalDate validUntil = result.getObject("valid_until", LocalDate.class);

                String status = result.getString("status");

                double totalAmount = result.getDouble("total_amount");

                Quotation quotation = new Quotation(
                        quotationId,
                        quotationNo,
                        customerId,
                        userId,
                        quotationDate,
                        validUntil,
                        status,
                        totalAmount
                );

                quotationList.add(quotation);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return quotationList;
    }
    
    public String getCustomerName(int customerId) {

        String name = null;

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT customer_name FROM customers "
                    + "WHERE customer_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, customerId);

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {
                name = result.getString("customer_name");
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return name;
    }
    
    public int getQuotationId(String quotationNo) throws SQLException {

        String sql = """
            SELECT quotation_id
            FROM quotations
            WHERE quotation_no = ?
            """;

        conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement pstm = conn.prepareStatement(sql)) {

            pstm.setString(1, quotationNo);

            try (ResultSet rs = pstm.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("quotation_id");
                }

            }
        }

        return -1;
    }
    
    //=================== Mark as Rejected / Accepted ===================
    
    @FXML
    private Button acceptBtn;

    @FXML
    private Button rejectBtn;
    
    @FXML
    void clickAcceptBtn(ActionEvent event) {
        QuotationTbl selectedQuotation
                = quotationTbl.getSelectionModel().getSelectedItem();

        if (selectedQuotation == null) {

            Notify.showErrorNotification(
                    "No Selection",
                    "Please select a quotation first."
            );

            return;
        }

        try {
            acceptQuotation(getQuotationId(selectedQuotation.getQuotaNo()));
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }
    }

    @FXML
    void clickRejectBtn(ActionEvent event) {
        QuotationTbl selectedQuotation
                = quotationTbl.getSelectionModel().getSelectedItem();

        if (selectedQuotation == null) {

            Notify.showErrorNotification(
                    "No Selection",
                    "Please select a quotation first."
            );

            return;
        }

        try{
            rejectQuotation(getQuotationId(selectedQuotation.getQuotaNo()));
        } catch (SQLException e){
            e.printStackTrace();
            return;
        }
        
        
    }

    private void rejectQuotation(int quotationId) {

        String updateQuotationQuery = """
            UPDATE quotations
            SET status = ?
            WHERE quotation_id = ?
            AND status = ?
            """;

        String releaseContainersQuery = """
            UPDATE containers
            SET status = ?
            WHERE container_id IN (
                SELECT container_id
                FROM quotation_items
                WHERE quotation_id = ?
            )
            AND status = ?
            """;

        try {

            conn = DBConnection.getInstance().getConnection();

            conn.setAutoCommit(false);

            try (PreparedStatement pstm = conn.prepareStatement(updateQuotationQuery)) {

                pstm.setString(1, QuotaStatus.REJECTED.getName());
                pstm.setInt(2, quotationId);
                pstm.setString(3, QuotaStatus.DRAFT.getName());

                int affectedRows = pstm.executeUpdate();

                if (affectedRows != 1) {
                    conn.rollback();

                    Notify.showErrorNotification(
                            "Rejection Failed",
                            "Only draft quotations can be rejected."
                    );

                    return;
                }
            }

            try (PreparedStatement pstm = conn.prepareStatement(releaseContainersQuery)) {

                pstm.setString(1, ContainerStatus.AVAILABLE.getName());
                pstm.setInt(2, quotationId);
                pstm.setString(3, ContainerStatus.RESERVED.getName());

                pstm.executeUpdate();
            }

            conn.commit();

            loadQuotationTable();

            Notify.showNotification(
                    "Quotation Rejected",
                    "Quotation rejected and containers released successfully."
            );

        } catch (SQLException e) {

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

            Notify.showErrorNotification(
                    "Rejection Failed",
                    "Unable to reject quotation."
            );

        } finally {

            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private void acceptQuotation(int quotationId){
        String updateQuotationQuery = """
            UPDATE quotations
            SET status = ?
            WHERE quotation_id = ?
            AND status = ?
            """;

        try {

            conn = DBConnection.getInstance().getConnection();

            conn.setAutoCommit(false);

            try (PreparedStatement pstm = conn.prepareStatement(updateQuotationQuery)) {

                pstm.setString(1, QuotaStatus.ACCEPTED.getName());
                pstm.setInt(2, quotationId);
                pstm.setString(3, QuotaStatus.DRAFT.getName());

                int affectedRows = pstm.executeUpdate();

                if (affectedRows != 1) {
                    conn.rollback();

                    Notify.showErrorNotification(
                            "Acception Failed",
                            "Only draft quotations can be accepted."
                    );

                    return;
                }
            }

            conn.commit();

            loadQuotationTable();

            Notify.showNotification(
                    "Quotation Accepted",
                    "Quotation accepted successfully."
            );

        } catch (SQLException e) {

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

            Notify.showErrorNotification(
                    "Acception Failed",
                    "Unable to accept quotation."
            );

        } finally {

            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    //=================== Search Quotation ===================
    
    @FXML
    private TextField searchQuotaNo;

    @FXML
    void typeSearchQuotaNo(KeyEvent event) {
        String searchText = searchQuotaNo.getText().trim();

        if (searchText.isEmpty()) {
            loadQuotationTable();
        } else {
            loadSearchQuotationTable(searchText);
        }
    }
    
    public List<Quotation> searchQuotations(String searchText) {

        List<Quotation> quotationList = new ArrayList<>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM quotations "
                    + "WHERE quotation_no LIKE ? "
                    + "ORDER BY quotation_id DESC";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, "%" + searchText + "%");

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {

                int quotationId = result.getInt("quotation_id");
                String quotationNo = result.getString("quotation_no");
                int customerId = result.getInt("customer_id");
                int userId = result.getInt("user_id");

                LocalDate quotationDate = result.getObject(
                        "quotation_date", LocalDate.class);

                LocalDate validUntil = result.getObject(
                        "valid_until", LocalDate.class);

                String status = result.getString("status");
                double totalAmount = result.getDouble("total_amount");

                Quotation quotation = new Quotation(
                        quotationId,
                        quotationNo,
                        customerId,
                        userId,
                        quotationDate,
                        validUntil,
                        status,
                        totalAmount
                );

                quotationList.add(quotation);
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return quotationList;
    }
    
    public void loadSearchQuotationTable(String searchText) {

        List<Quotation> quotationList = searchQuotations(searchText);

        List<QuotationTbl> quotationTblList = new ArrayList<>();

        for (Quotation q : quotationList) {

            LocalDate date = q.getQuotationDate();
            LocalDate validDate = q.getValidUntil();

            DateTimeFormatter formatter
                    = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            String dateStr = date.format(formatter);
            String validDateStr = validDate.format(formatter);

            QuotationTbl qTbl = new QuotationTbl(
                    q.getqNo(),
                    getCustomerName(q.getCustomerId()),
                    dateStr,
                    validDateStr,
                    q.getStatus(),
                    String.valueOf(q.getTotalAmount())
            );

            quotationTblList.add(qTbl);
        }

        ObservableList<QuotationTbl> obList
                = FXCollections.observableArrayList(quotationTblList);

        quotationTbl.setItems(obList);
    }

}
