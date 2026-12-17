package lk.ijse.containermanagementsystem.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.table.RecentSalesTbl;

public class DashboardController implements Initializable {
    
    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        colInvoice.setCellValueFactory(new PropertyValueFactory<>("invoice"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customer"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        
        welcomeLabel.setText("Welcome, " + LoginController.loginUser.getFullName()+"!");
        updateStockCount();
        updateLowCategoryCount();
        loadRecentSales();
        loadMonthlySales();
        loadMonthlySalesChart();
        loadMonthlyPurchasesChart();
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
    private AnchorPane subPane;
    
    @FXML
    private Label stockCountLabel;
    
    @FXML
    private Label welcomeLabel;
    
    @FXML
    private Label lowCountText;
    
    
    @FXML
    private Button allSalesNavBtn;

    @FXML
    private TableView<RecentSalesTbl> recentSalesTbl;

    @FXML
    private TableColumn<RecentSalesTbl, String> colAmount;

    @FXML
    private TableColumn<RecentSalesTbl, String> colCustomer;

    @FXML
    private TableColumn<RecentSalesTbl, String> colInvoice;

    @FXML
    private TableColumn<RecentSalesTbl, String> colStatus;

    @FXML
    private Label monthlySalesText;

    @FXML
    private Button newCustomerNavBtn;

    @FXML
    private Button newSaleNavBtn;

    @FXML
    private Label pendingPaymentsText;

    @FXML
    private Button reportsNavBtn;
    
    @FXML
    private BarChart<String, Number> monthlySalesChart;

    @FXML
    private CategoryAxis monthAxis;

    @FXML
    private NumberAxis salesAxis;
    
    @FXML
    private BarChart<String, Number> monthlyPurchasesChart;

    @FXML
    private CategoryAxis purchaseMonthAxis;

    @FXML
    private NumberAxis purchaseAmountAxis;

    @FXML
    void clickAllSalesNavBtn(ActionEvent event) throws IOException {
        loadFxml("Sale");
    }

    @FXML
    void clickNewCustomerNavBtn(ActionEvent event) throws IOException {
        loadFxml("Customer");
    }

    @FXML
    void clickNewSaleNavBtn(ActionEvent event) throws IOException {
        loadFxml("NewSale");
    }

    @FXML
    void clickReportsNavBtn(ActionEvent event) throws IOException {
        loadFxml("Report");
    }
    
    public void loadMonthlySales() {

        String sql = "SELECT COALESCE(SUM(total_amount), 0) AS monthly_sales "
                + "FROM sales "
                + "WHERE MONTH(sale_date) = MONTH(CURDATE()) "
                + "AND YEAR(sale_date) = YEAR(CURDATE())";

        try {
            conn = DBConnection.getInstance().getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                double total = rs.getDouble("monthly_sales");
                monthlySalesText.setText(String.format("%.2f", total));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void loadPendingPayments() {

        String sql = "SELECT COALESCE(SUM(s.total_amount - COALESCE(p.total_paid, 0)), 0) AS pending_balance "
                + "FROM sales s "
                + "LEFT JOIN ("
                + "    SELECT sale_id, SUM(amount) AS total_paid "
                + "    FROM customer_payments "
                + "    GROUP BY sale_id "
                + ") p ON s.sale_id = p.sale_id";

        try {
            conn = DBConnection.getInstance().getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                double pending = rs.getDouble("pending_balance");

                pendingPaymentsText.setText(String.format("%.2f", pending));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void loadRecentSales() {

        ObservableList<RecentSalesTbl> salesList = FXCollections.observableArrayList();

        String sql = "SELECT s.invoice_no, c.customer_name, "
                + "s.total_amount, s.payment_status "
                + "FROM sales s "
                + "INNER JOIN customers c ON s.customer_id = c.customer_id "
                + "ORDER BY s.sale_id DESC LIMIT 2";

        try {
            conn = DBConnection.getInstance().getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                salesList.add(new RecentSalesTbl(
                        rs.getString("invoice_no"),
                        rs.getString("customer_name"),
                        String.format("%.2f", rs.getDouble("total_amount")),
                        rs.getString("payment_status")
                ));
            }

            recentSalesTbl.setItems(salesList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void updateStockCount(){
        
        try{
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT SUM(qty_on_hand) AS stock_count FROM inventory_stock;";

            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet result = pstmt.executeQuery();
            
            while(result.next()){
                stockCountLabel.setText(result.getString("stock_count"));
            }
            
            pstmt.close();
            
        } catch (SQLException e){
            e.printStackTrace();
        }    
    }
    
    public void updateLowCategoryCount(){
        try{
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT COUNT(stock_id) FROM inventory_stock WHERE qty_on_hand <= reorder_level";
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet result = pstmt.executeQuery();
            
            while(result.next()){
                lowCountText.setText(result.getString("COUNT(stock_id)"));
            }
            
            pstmt.close();
            
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
    
    public void loadMonthlySalesChart() {

        int year = LocalDate.now().getYear();

        Map<Integer, Double> monthlySales = new LinkedHashMap<>();

        // Initialize all months with zero
        for (int i = 1; i <= 12; i++) {
            monthlySales.put(i, 0.0);
        }

        String sql = """
            SELECT
                MONTH(sale_date) AS month,
                SUM(total_amount) AS monthly_sales
            FROM sales
            WHERE YEAR(sale_date) = ?
            GROUP BY MONTH(sale_date)
            ORDER BY MONTH(sale_date)
            """;

        try {
            Connection conn = DBConnection.getInstance().getConnection();

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, year);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int month = rs.getInt("month");
                double amount = rs.getDouble("monthly_sales");

                monthlySales.put(month, amount);
            }

            // Create chart series
            XYChart.Series<String, Number> series
                    = new XYChart.Series<>();

            series.setName("Sales");

            String[] months = {
                "Jan", "Feb", "Mar", "Apr",
                "May", "Jun", "Jul", "Aug",
                "Sep", "Oct", "Nov", "Dec"
            };

            for (int i = 1; i <= 12; i++) {

                series.getData().add(
                        new XYChart.Data<>(
                                months[i - 1],
                                monthlySales.get(i)
                        )
                );
            }

            // Configure chart
            monthAxis.setCategories(
                    FXCollections.observableArrayList(months)
            );

            monthlySalesChart.getData().clear();
            monthlySalesChart.getData().add(series);

            monthlySalesChart.setAnimated(false);

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void loadMonthlyPurchasesChart() {

        int year = LocalDate.now().getYear();

        Map<Integer, Double> monthlyPurchases = new LinkedHashMap<>();

        // Initialize all months with zero
        for (int i = 1; i <= 12; i++) {
            monthlyPurchases.put(i, 0.0);
        }

        String sql = """
            SELECT
                MONTH(order_date) AS month,
                SUM(total_amount) AS monthly_purchases
            FROM purchase_orders
            WHERE YEAR(order_date) = ?
              AND status = 'Received'
            GROUP BY MONTH(order_date)
            ORDER BY MONTH(order_date)
            """;

        try {

            Connection conn = DBConnection.getInstance().getConnection();

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, year);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int month = rs.getInt("month");

                double amount = rs.getDouble("monthly_purchases");

                monthlyPurchases.put(month, amount);
            }

            String[] months = {
                "Jan", "Feb", "Mar", "Apr",
                "May", "Jun", "Jul", "Aug",
                "Sep", "Oct", "Nov", "Dec"
            };

            XYChart.Series<String, Number> series
                    = new XYChart.Series<>();

            series.setName("Purchases");

            for (int i = 1; i <= 12; i++) {

                series.getData().add(
                        new XYChart.Data<>(
                                months[i - 1],
                                monthlyPurchases.get(i)
                        )
                );
            }

            purchaseMonthAxis.setCategories(
                    FXCollections.observableArrayList(months)
            );

            monthlyPurchasesChart.getData().clear();

            monthlyPurchasesChart.getData().add(series);

            monthlyPurchasesChart.setAnimated(false);

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
