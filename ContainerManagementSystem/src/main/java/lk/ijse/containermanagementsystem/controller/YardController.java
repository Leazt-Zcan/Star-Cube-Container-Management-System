package lk.ijse.containermanagementsystem.controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.Container;
import lk.ijse.containermanagementsystem.model.StockMovement;
import lk.ijse.containermanagementsystem.model.YardLocation;
import lk.ijse.containermanagementsystem.model.enums.MovementType;
import lk.ijse.containermanagementsystem.model.enums.YardSlotStatus;
import lk.ijse.containermanagementsystem.model.table.LocationTbl;

public class YardController implements Initializable {
    
    LocationTbl selectedLocation = null;
    Connection conn;
    
    private final String ZONE_REGEX = "^[A-Z]$";
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCapacity.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        colSlot.setCellValueFactory(new PropertyValueFactory<>("slot"));
        colBlockCode.setCellValueFactory(new PropertyValueFactory<>("blockCode"));
        colZone.setCellValueFactory(new PropertyValueFactory<>("zone"));
        
        colStatus.setCellFactory(col -> new TableCell<LocationTbl, Void>() {

            Label labelFree = new Label("Available");

            {
                labelFree.setStyle(
                        "-fx-background-color: #143D2B;"
                        + "-fx-text-fill: #4ADE80;"
                        + "-fx-padding: 4px 12px;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-font-family:\"Google Sans\";"
                );
            }

            Label labelOcc = new Label("Reserved");

            {
                labelOcc.setStyle(
                        "-fx-background-color: #493D32;"
                        + "-fx-text-fill: #EBC99D;"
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

                LocationTbl loc = getTableRow().getItem();

                if (loc.getStatus().equals("Free")) {
                    setGraphic(labelFree);
                } else {
                    setGraphic(labelOcc);
                }

            }

        });
        
        blockStatusBox.getItems().addAll(YardSlotStatus.values());
        blockStatusBox.getSelectionModel().select(YardSlotStatus.FREE);
        capacityText.setText("1");
        
        loadLocationTable();
        loadContainerComboBox();
        loadFromLocationComboBox();
        loadToLocationComboBox();
    }
    
    //========================= Location Table =========================
    
    @FXML
    private TableView<LocationTbl> locationTable;

    @FXML
    private TableColumn<LocationTbl, String> colBlockCode;

    @FXML
    private TableColumn<LocationTbl, String> colCapacity;

    @FXML
    private TableColumn<LocationTbl, String> colId;

    @FXML
    private TableColumn<LocationTbl, String> colSlot;

    @FXML
    private TableColumn<LocationTbl, Void> colStatus;

    @FXML
    private TableColumn<LocationTbl, String> colZone;
    
    @FXML
    private Button addLocationBtn;

    @FXML
    private TextField blockCodeText;

    @FXML
    private ComboBox<YardSlotStatus> blockStatusBox;

    @FXML
    private TextField capacityText;

    @FXML
    private Button clearBtn;
    
    @FXML
    private Button deleteLocationBtn;

    @FXML
    private TextField searchLocationText;

    @FXML
    private TextField slotNoText;

    @FXML
    private Button updateLocationBtn;
    
    @FXML
    private Button moveBtn;

    @FXML
    private TextField zoneText;

    //========================= Add Location =========================
    
    public void addLocation(YardLocation yard){
        selectedLocation = null;

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "INSERT INTO "
                    + "yard_locations(yard_zone, block_code, slot_no, capacity, status) "
                    + "VALUES(?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, yard.getYardZone());
            pstmt.setString(2, yard.getBlockCode());
            pstmt.setInt(3, yard.getSlotNo());
            pstmt.setInt(4, yard.getCapacity());
            pstmt.setString(5, yard.getStatus());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "Yard Location Saved Successfully!");
                loadLocationTable();
                loadFromLocationComboBox();
                loadToLocationComboBox();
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
    void clickAddLocationBtn(ActionEvent event) {
        String yardZone = null;
        String yardBlock = null;
        int yardSlot = 0;
        int yardCap = 0;
        String yardStatus = null;

        try {
            yardZone = zoneText.getText();
            yardBlock = blockCodeText.getText();
            yardSlot = Integer.parseInt(slotNoText.getText());
            yardCap = Integer.parseInt(capacityText.getText());
            yardStatus = blockStatusBox.getSelectionModel().getSelectedItem().getName();
        } catch (Exception e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        if (!yardZone.matches(ZONE_REGEX) || yardZone == null) {
            Notify.showErrorNotification("Error", "Invalid Zone name!");
        } else if (yardBlock.isEmpty() || yardBlock == null) {
            Notify.showErrorNotification("Error", "Invalid Block Code!");
        } else if (yardStatus == null) {
            Notify.showErrorNotification("Error", "Please select Status!");
        } else if (yardSlot > 100 || yardSlot < 1) {
            Notify.showErrorNotification("Error", "Invalid Slot number");
        } else if (yardCap > 3 || yardCap < 1) {
            Notify.showErrorNotification("Error", "Invalid Capacity!");
        } else {
            YardLocation locationModel = new YardLocation(
                    0, yardZone, yardBlock, yardSlot, yardCap, yardStatus
            );
            addLocation(locationModel);
            cleanFields();
        }
    }
    
    //========================= Update Location =========================

    public void updateLocation(YardLocation yard){
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "UPDATE yard_locations SET  "
                    + "yard_zone=? , block_code=?, slot_no=?, capacity=? "
                    + "WHERE location_id=?";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, yard.getYardZone());
            pstmt.setString(2, yard.getBlockCode());
            pstmt.setInt(3, yard.getSlotNo());
            pstmt.setInt(4, yard.getCapacity());
            pstmt.setInt(5, yard.getLocationId());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "Yard Location Updated Successfully!");
                loadLocationTable();
                loadFromLocationComboBox();
                loadToLocationComboBox();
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
    void clickUpdateLocationBtn(ActionEvent event) {
        if (selectedLocation == null) {
            Notify.showErrorNotification("Error", "Please select a valid location.");
            return;
        }
        
        int yardId = Integer.parseInt(selectedLocation.getId());
        String yardZone = null;
        String yardBlock = null;
        int yardSlot = 0;
        int yardCap = 0;
        String yardStatus = null;

        try {
            yardZone = zoneText.getText();
            yardBlock = blockCodeText.getText();
            yardSlot = Integer.parseInt(slotNoText.getText());
            yardCap = Integer.parseInt(capacityText.getText());
            yardStatus = blockStatusBox.getSelectionModel().getSelectedItem().getName();
        } catch (Exception e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
            return;
        }

        if (!yardZone.matches(ZONE_REGEX) || yardZone == null) {
            Notify.showErrorNotification("Error", "Invalid Zone name!");
        } else if (yardBlock.isEmpty() || yardBlock == null) {
            Notify.showErrorNotification("Error", "Invalid Block Code!");
        } else if (yardStatus == null) {
            Notify.showErrorNotification("Error", "Please select Status!");
        } else if (yardSlot > 100 || yardSlot < 1) {
            Notify.showErrorNotification("Error", "Invalid Slot number");
        } else if (yardCap > 3 || yardCap < 1) {
            Notify.showErrorNotification("Error", "Invalid Capacity!");
        } else {
            YardLocation locationModel = new YardLocation(
                    yardId, yardZone, yardBlock, yardSlot, yardCap, yardStatus
            );
            updateLocation(locationModel);
            cleanFields();
        }
    }
    
    //========================= Delete Location =========================

    public void deleteLocation(String id) {
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "DELETE FROM yard_locations WHERE location_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, id);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                Notify.showNotification("Success", "Location Deleted Successfully!");
                loadLocationTable();
                loadFromLocationComboBox();
                loadToLocationComboBox();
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
    void clickDeleteLocationBtn(ActionEvent event) {
        if (selectedLocation == null) {
            Notify.showErrorNotification("Error", "Please select a valid location.");
            return;
        }

        String locID = selectedLocation.getId();

        deleteLocation(locID);
        cleanFields();
        selectedLocation= null;
        loadLocationTable();
    }
    
    //========================= Search Location Table =========================

    public void searchLocation(){
        List<YardLocation> locList = new ArrayList<YardLocation>();
        String search = searchLocationText.getText();

        if (!search.isEmpty()) {
            try {

                conn = DBConnection.getInstance().getConnection();

                String query = "SELECT * FROM yard_locations WHERE block_code LIKE ?";

                PreparedStatement pstmt = conn.prepareStatement(query);

                pstmt.setString(1, "%" + search + "%");

                ResultSet result = pstmt.executeQuery();

                while (result.next()) {

                    int id = result.getInt("location_id");
                    String zone = result.getString("yard_zone");
                    String block = result.getString("block_code");
                    int slot = result.getInt("slot_no");
                    int cap = result.getInt("capacity");
                    String status = result.getString("status");

                    YardLocation cat = new YardLocation(
                            id, zone, block, slot, cap, status
                    );
                    locList.add(cat);
                }

                loadSpecificLocationTable(locList);

                pstmt.close();

            } catch (SQLException e) {
                e.printStackTrace();
                Notify.showErrorNotification("Error", "Something went wrong");
            }

        } else if (search.isEmpty()) {
            loadLocationTable();
        }
    }
    
    @FXML
    void typeGetSearchLocation(KeyEvent event) {
        searchLocation();
    }
    
    //========================= Load Location Table =========================

    public void loadSpecificLocationTable(List<YardLocation> locList){
        List<LocationTbl> locTblList = new ArrayList<LocationTbl>();

        for (YardLocation l : locList) {
            LocationTbl locTbl = new LocationTbl(
                    String.valueOf(l.getLocationId()),
                    l.getBlockCode(),
                    l.getYardZone(),
                    String.valueOf(l.getSlotNo()),
                    String.valueOf(l.getCapacity()),
                    l.getStatus()
            );
            locTblList.add(locTbl);
        }

        ObservableList<LocationTbl> obList = FXCollections.observableArrayList(locTblList);
        locationTable.setItems(obList);
    }
    
    private void loadLocationTable() {
        List<YardLocation> locList = getAllLocations();

        List<LocationTbl> locTblList = new ArrayList<LocationTbl>();

        for (YardLocation l : locList) {
            LocationTbl locTbl = new LocationTbl(
                    String.valueOf(l.getLocationId()),
                    l.getBlockCode(),
                    l.getYardZone(),
                    String.valueOf(l.getSlotNo()),
                    String.valueOf(l.getCapacity()),
                    l.getStatus()
            );
            locTblList.add(locTbl);
        }

        ObservableList<LocationTbl> obList = FXCollections.observableArrayList(locTblList);
        locationTable.setItems(obList);
    }

    public List<YardLocation> getAllLocations() {

        List<YardLocation> locList = new ArrayList<YardLocation>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM yard_locations";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("location_id"));
                String zone = result.getString("yard_zone");
                String block = result.getString("block_code");
                int slot = Integer.parseInt(result.getString("slot_no"));
                int capacity = Integer.parseInt(result.getString("capacity"));
                String status = result.getString("status");
                
                YardLocation loc = new YardLocation(
                        id, zone, block, slot, capacity, status
                );
                locList.add(loc);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        return locList;

    }

    @FXML
    void selectBlockStatusBox(ActionEvent event) {

    }

    //========================= Reset =========================

    @FXML
    void clickClearBtn(ActionEvent event) {
        cleanFields();
    }
    
    public void cleanFields(){
        blockCodeText.setText("");
        capacityText.setText("1");
        slotNoText.setText("");
        zoneText.setText("");
        blockStatusBox.getSelectionModel().select(YardSlotStatus.FREE);
        blockStatusBox.setDisable(false);
        containerComboBox.getSelectionModel().clearSelection();
        fromLocationComboBox.getSelectionModel().clearSelection();
        toLocationComboBox.getSelectionModel().clearSelection();
    }
    
    
    @FXML
    void clickGetLocationInfo(MouseEvent event) {
        selectedLocation = locationTable.getSelectionModel().getSelectedItem();
        blockCodeText.setText(selectedLocation.getBlockCode());
        slotNoText.setText(selectedLocation.getSlot());
        zoneText.setText(selectedLocation.getZone());
        capacityText.setText("1");
        
        for (YardSlotStatus status : YardSlotStatus.values()) {
            if(selectedLocation.getStatus().equals(status.getName())){
                blockStatusBox.getSelectionModel().select(status);
            }
        }
        
        blockStatusBox.setDisable(true);
    }
    
    @FXML
    void selectToLocation(ActionEvent event) {

    }
    
    //========================= STOCK MOVEMENT HANDLING =========================
    //========================= Load STOCK MOVEMENT Combo Boxes =========================
        
    @FXML
    private ComboBox<Container> containerComboBox;

    @FXML
    private ComboBox<YardLocation> fromLocationComboBox;

    @FXML
    private ComboBox<YardLocation> toLocationComboBox;
    
    private void loadFromLocationComboBox() {
        List<YardLocation> locList = new ArrayList<YardLocation>();
        ObservableList<YardLocation> locObList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM yard_locations WHERE status='Occupied' "
                    + "ORDER BY block_code ASC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("location_id"));
                String zone = result.getString("yard_zone");
                String block = result.getString("block_code");
                int slot = Integer.parseInt(result.getString("slot_no"));
                int capacity = Integer.parseInt(result.getString("capacity"));
                String status = result.getString("status");

                YardLocation loc = new YardLocation(
                        id, zone, block, slot, capacity, status
                );
                locList.add(loc);
            }

            locObList.addAll(locList);

            fromLocationComboBox.setItems(locObList);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }
    
    private void loadToLocationComboBox() {

        List<YardLocation> locList = new ArrayList<YardLocation>();

        ObservableList<YardLocation> locObList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM yard_locations WHERE status='Free' "
                    + "ORDER BY block_code ASC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("location_id"));
                String zone = result.getString("yard_zone");
                String block = result.getString("block_code");
                int slot = Integer.parseInt(result.getString("slot_no"));
                int capacity = Integer.parseInt(result.getString("capacity"));
                String status = result.getString("status");

                YardLocation loc = new YardLocation(
                        id, zone, block, slot, capacity, status
                );
                locList.add(loc);
            }

            locObList.addAll(locList);

            toLocationComboBox.setItems(locObList);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }
    
    public void loadContainerComboBox(){
        
        List<Container> contList = new ArrayList<Container>();
        ObservableList<Container> obList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM containers WHERE location_id IS NOT NULL ORDER BY container_id ASC";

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
            
            obList.addAll(contList);
            
            containerComboBox.setItems(obList);
            
            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

    }
    
    @FXML
    void selectContainerComboBox(ActionEvent event) {
        int id = containerComboBox.getSelectionModel().getSelectedItem().getLocationId();
        for (YardLocation item : fromLocationComboBox.getItems()) {
            if(item.getLocationId() == id){
                fromLocationComboBox.getSelectionModel().select(item);
                break;
            }
        }
    }

    @FXML
    void selectFromLocation(ActionEvent event) {
        int id = fromLocationComboBox.getSelectionModel().getSelectedItem().getLocationId();
        for (Container item : containerComboBox.getItems()) {
            if (item.getLocationId() == id) {
                containerComboBox.getSelectionModel().select(item);
                break;
            }
        }
    }
    
    //========================= STOCK MOVING =========================    
    
    public void moveStock(){
        int contId = 0;
        int fromId = 0;
        int toId = 0;
        
        try{
            contId = containerComboBox.getSelectionModel().getSelectedItem().getContainerId();
            fromId = fromLocationComboBox.getSelectionModel().getSelectedItem().getLocationId();
            toId = toLocationComboBox.getSelectionModel().getSelectedItem().getLocationId();
        } catch (Exception e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Please fill all fields!");
            return;
        }
        
        StockMovement move = new StockMovement(
                0,
                contId,
                fromId,
                toId,
                LoginController.loginUser.getUserId(),
                MovementType.MOVED.getName(),
                LocalDateTime.now()
        );
        
        
        handleMovingStock(move);
    }
    
    public void handleMovingStock(StockMovement move){
        try{
            conn.setAutoCommit(false);
            
            int r1 = updateMovementTable(move);
            int r2 = updateContainerLocation(move);
            int r3 = updateLocationStatus(move);
            
            if(r1 > 0 && r2 > 0 && r3 > 0) {
                
                conn.commit();
                conn.setAutoCommit(true);
                Notify.showNotification("Success", "Container moved successfully!");
                loadLocationTable();
                loadContainerComboBox();
                loadFromLocationComboBox();
                loadToLocationComboBox();
                
            } else {
                conn.rollback();
                conn.setAutoCommit(true);
                Notify.showErrorNotification("Error", "Something went wrong!");
            }
            
        }catch(SQLException e){
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }
        cleanFields();
    }
    
    private int updateMovementTable(StockMovement move) throws SQLException {
            
        String query = "INSERT INTO "
                    + "stock_movements("
                    + "container_id,"
                    + "from_location_id,"
                    + "to_location_id,"
                    + "user_id,"
                    + "movement_type,"
                    + "moved_at) "
                    + "VALUES(?,?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, move.getContainerId());
            pstmt.setInt(2, move.getFromLocationId());
            pstmt.setInt(3, move.getToLocationId());
            pstmt.setInt(4, move.getUserId());
            pstmt.setString(5, move.getMovementType());
            pstmt.setObject(6, move.getMovedAt());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                System.out.println("Movement history updated");
            } else {
                System.out.println("Something went wrong(movement history)!");
            }

            pstmt.close();
            
            return result;
    }
    
    private int updateContainerLocation(StockMovement move) throws SQLException {
        
        String query = "UPDATE containers SET "
                + "location_id=? "
                + "WHERE container_id=?";

        PreparedStatement pstmt = conn.prepareStatement(query);

        pstmt.setInt(1, move.getToLocationId());
        pstmt.setInt(2, move.getContainerId());

        int result = pstmt.executeUpdate();

        if (result > 0) {
            System.out.println("Container location changed");
        } else {
            System.out.println("Error changing container location");
        }

        pstmt.close();
        return result;
    }
    
    private int updateLocationStatus(StockMovement move) throws SQLException{
        String freeQuery = "UPDATE yard_locations SET "
                + "status=? "
                + "WHERE location_id=?";

        PreparedStatement pstmt = conn.prepareStatement(freeQuery);

        pstmt.setString(1, YardSlotStatus.FREE.getName());
        pstmt.setInt(2, move.getFromLocationId());

        int result = pstmt.executeUpdate();

        if (result > 0) {
            System.out.println("From slot changed to free");
        } else {
            System.out.println("Error changing from slot location");
        }

        pstmt.close();
        
        String occupyQuery = "UPDATE yard_locations SET "
                + "status=? "
                + "WHERE location_id=?";

        PreparedStatement pstmt2 = conn.prepareStatement(occupyQuery);

        pstmt2.setString(1, YardSlotStatus.OCCUPIED.getName());
        pstmt2.setInt(2, move.getToLocationId());

        int result2 = pstmt2.executeUpdate();

        if (result2 > 0) {
            System.out.println("To slot changed to occupied");
        } else {
            System.out.println("Error changing to slot location");
        }

        pstmt2.close();
        
        if(result > 0 && result2 > 0){
            return 1;
        } else {
            return 0;
        }
    }
    
    @FXML
    void clickMoveBtn(ActionEvent event) {
        moveStock();
    }
    
}