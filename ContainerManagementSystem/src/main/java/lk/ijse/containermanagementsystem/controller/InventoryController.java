package lk.ijse.containermanagementsystem.controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.InventoryStock;
import lk.ijse.containermanagementsystem.model.StockMovement;
import lk.ijse.containermanagementsystem.model.table.MoveHistoryTbl;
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
        
        newLevelText.setDisable(true);
        okBtn.setDisable(true);

        stockTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {

                    if (newValue != null) {
                        newLevelText.setDisable(false);
                        okBtn.setDisable(false);

                        newLevelText.setText(String.valueOf(newValue.getReOrder()));
                    } else {
                        newLevelText.setDisable(true);
                        okBtn.setDisable(true);

                        newLevelText.clear();
                    }
                });
        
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
        
        colDateTime.setCellValueFactory(new PropertyValueFactory<>("dateTime"));
        colContainerNo.setCellValueFactory(new PropertyValueFactory<>("containerNo"));
        colMovement.setCellValueFactory(new PropertyValueFactory<>("movement"));
        colFrom.setCellValueFactory(new PropertyValueFactory<>("from"));
        colTo.setCellValueFactory(new PropertyValueFactory<>("to"));
        colBy.setCellValueFactory(new PropertyValueFactory<>("by"));
        loadMovementHistoryTable();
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
    
    //========================= Movement History Table =========================
    
    @FXML
    private TableView<MoveHistoryTbl> moveHistoryTable;
    
    @FXML
    private TableColumn<MoveHistoryTbl, String> colContainerNo;

    @FXML
    private TableColumn<MoveHistoryTbl, String> colDateTime;

    @FXML
    private TableColumn<MoveHistoryTbl, String> colFrom;
    
    @FXML
    private TableColumn<MoveHistoryTbl, String> colMovement;
    
    @FXML
    private TableColumn<MoveHistoryTbl, String> colBy;
    
    @FXML
    private TableColumn<MoveHistoryTbl, String> colTo;

    public void loadMovementHistoryTable(){
        List<StockMovement> moveList = getAllMovements();

        List<MoveHistoryTbl> moveTblList = new ArrayList<MoveHistoryTbl>();

        for (StockMovement m : moveList) {
            MoveHistoryTbl moveTbl = new MoveHistoryTbl(
                    m.getMovedAt().format(DateTimeFormatter.ofPattern("dd-MM-yyyy, HH:mm:ss")),
                    getContainerNo(m.getContainerId()),
                    m.getMovementType(),
                    getBlockCode(m.getFromLocationId()),
                    getBlockCode(m.getToLocationId()),
                    getUsername(m.getUserId())
            );
            
            moveTblList.add(moveTbl);
        }

        ObservableList<MoveHistoryTbl> obList = FXCollections.observableArrayList(moveTblList);
        moveHistoryTable.setItems(obList);
    }
    
    public List<StockMovement> getAllMovements(){
        List<StockMovement> moveList = new ArrayList<StockMovement>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM stock_movements ORDER BY movement_id DESC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("movement_id"));
                int contId = Integer.parseInt(result.getString("container_id"));
                Integer fromId = result.getInt("from_location_id");
                Integer toId = result.getInt("to_location_id");
                int userId = Integer.parseInt(result.getString("user_id"));
                String movement = result.getString("movement_type");
                LocalDateTime dateTime = result.getObject("moved_at", LocalDateTime.class);
                StockMovement move = new StockMovement(
                        id,
                        contId,
                        fromId,
                        toId,
                        userId,
                        movement,
                        dateTime
                );
                moveList.add(move);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return moveList;
    }
    
    public String getBlockCode(int id){
        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT block_code FROM yard_locations "
                    + "WHERE location_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, id);

            ResultSet result = pstmt.executeQuery();

            String locationName = null;
            while (result.next()) {
                locationName = result.getString("block_code");
            }

            pstmt.close();
            return locationName;

        } catch (SQLException e) {
            return null;
        }
    }
    
    public String getUsername(int id) {
        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT username FROM users "
                    + "WHERE user_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, id);

            ResultSet result = pstmt.executeQuery();

            String username = null;
            while (result.next()) {
                username = result.getString("username");
            }

            pstmt.close();
            return username;

        } catch (SQLException e) {
            return null;
        }
    }
    
    public String getContainerNo(int id){
        try{
            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT container_no FROM containers "
                    + "WHERE container_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);
            
            pstmt.setInt(1, id);

            ResultSet result = pstmt.executeQuery();
            
            String contNo = null;
            while (result.next()) {
                contNo = result.getString("container_no");
            }
            
            pstmt.close();
            return contNo;
            
        } catch (SQLException e) {
            return null;
        }
    }
    
    //========================= Stock Refresh =========================
    
    @FXML
    private Button refreshBtn;
    
    @FXML
    void clickRefreshBtn(ActionEvent event) {
        refreshInventory();
    }
    
    public void refreshInventory(){
        
        String resetQuery = """
            UPDATE inventory_stock
            SET qty_on_hand = 0
            """;

        String refreshQuery = """
            INSERT INTO inventory_stock
            (category_id, condition_grade, qty_on_hand, reorder_level)

            SELECT
                category_id,
                condition_grade,
                COUNT(*) AS qty_on_hand,
                0 AS reorder_level

            FROM containers
                              
            WHERE status='Available' 

            GROUP BY category_id, condition_grade

            ON DUPLICATE KEY UPDATE
                qty_on_hand = VALUES(qty_on_hand)
            """;

        Connection conn = null;

        try {

            conn = DBConnection.getInstance().getConnection();

            conn.setAutoCommit(false);

            try (Statement stmt = conn.createStatement()) {

                stmt.executeUpdate(resetQuery);
                stmt.executeUpdate(refreshQuery);

            }

            conn.commit();

            loadStockTable();

            Notify.showNotification(
                    "Inventory Refreshed",
                    "Inventory quantities have been updated successfully."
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
                    "Refresh Failed",
                    "Unable to refresh inventory."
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
    
    // ==================== Adjust Reorder Levels ====================
    
    @FXML
    private TextField newLevelText;

    @FXML
    private Button okBtn;
    
    @FXML
    void clickOkBtn(ActionEvent event) {
        StockTbl selectedStock = stockTable.getSelectionModel().getSelectedItem();

        if (selectedStock == null) {
            return;
        }

        if (!newLevelText.getText().matches("^[0-9]+$")) {
            Notify.showErrorNotification("Invalid Input", "Enter a valid reorder level!");
            return;
        }

        int id = Integer.parseInt(selectedStock.getId());
        int newLevel = Integer.parseInt(newLevelText.getText());

        updateReorderLevel(id, newLevel);
    }
    
    public void updateReorderLevel(int id, int newLevel) {

        try {
            conn = DBConnection.getInstance().getConnection();

            String query = "UPDATE inventory_stock "
                    + "SET reorder_level = ? "
                    + "WHERE stock_id = ?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, newLevel);
            pstmt.setInt(2, id);

            int result = pstmt.executeUpdate();

            pstmt.close();

            if (result > 0) {
                loadStockTable();

                stockTable.getSelectionModel().clearSelection();

                Notify.showNotification("Success", "Reorder level updated successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();

            Notify.showErrorNotification("Error", "Unable to update reorder level!");
        }
    }

    
    // ==================== Search Stock ========================
    
    @FXML
    private TextField searchText;
    
    @FXML
    void typeSearchText(KeyEvent event) {
        String text = searchText.getText().trim();

        if (text.isEmpty()) {
            loadStockTable();
        } else {
            loadSearchStockTable(text);
        }
    }
    
    public List<InventoryStock> searchStock(String searchText) {

        List<InventoryStock> stockList = new ArrayList<>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT s.* FROM inventory_stock s "
                    + "INNER JOIN container_categories c "
                    + "ON s.category_id = c.category_id "
                    + "WHERE c.category_name LIKE ?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, "%" + searchText + "%");

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {

                int id = result.getInt("stock_id");
                int categoryId = result.getInt("category_id");
                String condition = result.getString("condition_grade");
                int qty = result.getInt("qty_on_hand");
                int reorder = result.getInt("reorder_level");

                InventoryStock stock = new InventoryStock(
                        id,
                        categoryId,
                        condition,
                        qty,
                        reorder
                );

                stockList.add(stock);
            }

            pstmt.close();

        } catch (SQLException e) {

            e.printStackTrace();

            Notify.showErrorNotification(
                    "Error", "Unable to search inventory stock!"
            );
        }

        return stockList;
    }
    
    public void loadSearchStockTable(String searchText) {

        List<InventoryStock> stockList = searchStock(searchText);

        List<StockTbl> stockTblList = new ArrayList<>();

        String alert = null;

        for (InventoryStock s : stockList) {

            if (s.getQtyOnHand() > s.getReorderLevel()) {
                alert = "OK";
            } else {
                alert = "Low Stock";
            }

            StockTbl stockTbl = new StockTbl(
                    String.valueOf(s.getStockId()),
                    getCategoryName(s.getCategoryId()),
                    s.getConditionGrade(),
                    s.getQtyOnHand(),
                    s.getReorderLevel(),
                    alert
            );

            stockTblList.add(stockTbl);
        }

        ObservableList<StockTbl> obList
                = FXCollections.observableArrayList(stockTblList);

        stockTable.setItems(obList);
    }
}
