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
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.InventoryStock;
import lk.ijse.containermanagementsystem.model.table.StockTbl;

public class InventoryController implements Initializable {
    
    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCondition.setCellValueFactory(new PropertyValueFactory<>("condition"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colReorderLevel.setCellValueFactory(new PropertyValueFactory<>("reOrder"));
        loadStockTable();
        //=========================
        
        colAlert.setCellFactory(col -> new TableCell<StockTbl, Void>(){
            
            Label labelOk = new Label("OK");
            {
                labelOk.setStyle(
                        "-fx-background-color: #143D2B;"
                        + "-fx-text-fill: #4ADE80;"
                        + "-fx-padding: 4px 12px;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-font-family:\"Google Sans\";"
                );
            }
            
            Label labelLow = new Label("Low Stock");
            {
                labelLow.setStyle(
                        "-fx-background-color: #451D24;"
                        + "-fx-text-fill: #FB7185;"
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

                
                StockTbl stock = getTableRow().getItem();
                
                if (stock.getQty() > stock.getReOrder()) {
                    setGraphic(labelOk);
                } else {
                    setGraphic(labelLow);
                }
                
            }
            
        });
        
        
    }

    //========================= Stock Table =========================
    
    @FXML
    private TableView<StockTbl> stockTable;
    
    @FXML
    private TableColumn<StockTbl, Void> colAlert;

    @FXML
    private TableColumn<StockTbl, String> colCategory;

    @FXML
    private TableColumn<StockTbl, String> colCondition;

    @FXML
    private TableColumn<StockTbl, Integer> colQty;

    @FXML
    private TableColumn<StockTbl, Integer> colReorderLevel;
    
    private void loadStockTable() {
        
        List<InventoryStock> stockList = getAllStock();

        List<StockTbl> stockTblList = new ArrayList<StockTbl>();
        String alert = null;
        
        for (InventoryStock s : stockList) {
            if (s.getQtyOnHand()>s.getReorderLevel()) {
                alert = "OK";
            } else {
                alert = "Low Stock";
            }
            
            StockTbl locTbl = new StockTbl(
                    String.valueOf(s.getStockId()),
                    getCategoryName(s.getCategoryId()),
                    s.getConditionGrade(),
                    s.getQtyOnHand(),
                    s.getReorderLevel(),
                    alert
            );
            stockTblList.add(locTbl);
        }

        ObservableList<StockTbl> obList = FXCollections.observableArrayList(stockTblList);
        stockTable.setItems(obList);
    }
    
    public List<InventoryStock> getAllStock(){
        List<InventoryStock> stockList = new ArrayList<InventoryStock>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM inventory_stock";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = result.getInt("stock_id");
                int categoryId = result.getInt("category_id");
                String condition = result.getString("condition_grade");
                int qty = result.getInt("qty_on_hand");
                int reorder = result.getInt("reorder_level");
                
                InventoryStock stock = new InventoryStock(
                        id, categoryId, condition, qty, reorder
                );
                stockList.add(stock);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return stockList;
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
            e.printStackTrace();
            return null;
        }
    }

}
