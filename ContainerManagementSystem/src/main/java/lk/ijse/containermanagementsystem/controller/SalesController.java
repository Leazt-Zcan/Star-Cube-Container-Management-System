package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.table.SalesTbl;

public class SalesController implements Initializable {

    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colInvoice.setCellValueFactory(new PropertyValueFactory<>("invoiceNo"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customer"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colPaid.setCellValueFactory(new PropertyValueFactory<>("paid"));
        colBalance.setCellValueFactory(new PropertyValueFactory<>("balance"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        loadSalesTable();
    }
    
    
    @FXML
    private Button newSaleBtn;

    @FXML
    private AnchorPane subPane;

    @FXML
    void clickNewSaleBtn(ActionEvent event) throws IOException {
        loadFxml("NewSale");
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
    private TableView<SalesTbl> saleTbl;
    
    @FXML
    private TableColumn<SalesTbl, String> colBalance;

    @FXML
    private TableColumn<SalesTbl, String> colCustomer;

    @FXML
    private TableColumn<SalesTbl, String> colDate;

    @FXML
    private TableColumn<SalesTbl, String> colInvoice;

    @FXML
    private TableColumn<SalesTbl, String> colPaid;

    @FXML
    private TableColumn<SalesTbl, String> colStatus;

    @FXML
    private TableColumn<SalesTbl, String> colTotal;

    public void loadSalesTable() {

        List<SalesTbl> salesList = getAllSales();

        ObservableList<SalesTbl> obList
                = FXCollections.observableArrayList(salesList);

        saleTbl.setItems(obList);
    }
    
    public List<SalesTbl> getAllSales() {

        List<SalesTbl> salesList = new ArrayList<>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT s.sale_id, s.invoice_no, "
                    + "DATE_FORMAT(s.sale_date, '%d-%m-%Y') AS sale_date, "
                    + "c.customer_name, "
                    + "s.total_amount, "
                    + "COALESCE(p.paid_amount, 0) AS paid_amount, "
                    + "(s.total_amount - COALESCE(p.paid_amount, 0)) AS balance, "
                    + "s.payment_status "
                    + "FROM sales s "
                    + "INNER JOIN customers c "
                    + "ON s.customer_id = c.customer_id "
                    + "LEFT JOIN ( "
                    + "SELECT sale_id, SUM(amount) AS paid_amount "
                    + "FROM customer_payments "
                    + "GROUP BY sale_id "
                    + ") p ON s.sale_id = p.sale_id "
                    + "ORDER BY s.sale_id DESC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {

                SalesTbl sales = new SalesTbl(
                        String.valueOf(result.getInt("sale_id")),
                        result.getString("invoice_no"),
                        result.getString("sale_date"),
                        result.getString("customer_name"),
                        String.format("%.2f", result.getDouble("total_amount")),
                        String.format("%.2f", result.getDouble("paid_amount")),
                        String.format("%.2f", result.getDouble("balance")),
                        result.getString("payment_status")
                );

                salesList.add(sales);
            }

            stmt.close();

        } catch (SQLException e) {

            e.printStackTrace();
            Notify.showErrorNotification("Error", "Unable to retrieve sales!");
        }

        return salesList;
    }
}
