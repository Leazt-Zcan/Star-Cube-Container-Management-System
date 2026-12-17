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
import lk.ijse.containermanagementsystem.model.ContainerCategory;
import lk.ijse.containermanagementsystem.model.YardLocation;
import lk.ijse.containermanagementsystem.model.enums.ConditionGrade;
import lk.ijse.containermanagementsystem.model.enums.ContainerStatus;
import lk.ijse.containermanagementsystem.model.enums.YardSlotStatus;
import lk.ijse.containermanagementsystem.model.table.ContainerTbl;

public class ContainerController implements Initializable {

    Connection conn;
    ContainerTbl selectedContainerTbl = null;
    Container selectedContainer = null;
    
    private final String CONTAINER_NO_REGEX = "^SCC[0-9]{15}$";
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNo.setCellValueFactory(new PropertyValueFactory<>("containerNo"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colLocation.setCellValueFactory(new PropertyValueFactory<>("location"));
        colCondition.setCellValueFactory(new PropertyValueFactory<>("condition"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        colStatus.setCellFactory(col -> new TableCell<ContainerTbl, Void>() {

            Label labelA = new Label("Available");

            {
                labelA.setStyle(
                        "-fx-background-color: #143D2B;"
                        + "-fx-text-fill: #4ADE80;"
                        + "-fx-padding: 4px 12px;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-font-family:\"Google Sans\";"
                );
            }

            Label labelR = new Label("Reserved");

            {
                labelR.setStyle(
                        "-fx-background-color: #493D32;"
                        + "-fx-text-fill: #EBC99D;"
                        + "-fx-padding: 4px 12px;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-font-family:\"Google Sans\";"
                );
            }
            
            Label labelS = new Label("Sold");
            
            {
                labelS.setStyle(
                        "-fx-background-color: #4A3F4A;"
                        + "-fx-text-fill: #D8C5D2;"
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

                ContainerTbl cont = getTableRow().getItem();

                if (cont.getStatus().equals("Available")) {
                    setGraphic(labelA);
                } else if (cont.getStatus().equals("Reserved")){
                    setGraphic(labelR);
                } else {
                    setGraphic(labelS);
                }

            }

        });
        
        conditionComboBox.getItems().addAll(ConditionGrade.values());
        statusComboBox.getItems().addAll(ContainerStatus.values());
        loadCategoryComboBox();
        loadLocationComboBox();
        loadContainerTable();
        
    }
    
    @FXML
    private ComboBox<ContainerCategory> categoryComboBox;
    
    @FXML
    private ComboBox<ConditionGrade> conditionComboBox;
    
    @FXML
    private ComboBox<YardLocation> locationComboBox;
    
    @FXML
    private ComboBox<ContainerStatus> statusComboBox;

    @FXML
    private Button clearBtn;
    
    
    //========================= Container Table =========================
    
    @FXML
    private TableView<ContainerTbl> containerTable;
    
    @FXML
    private TableColumn<ContainerTbl, String> colCategory;

    @FXML
    private TableColumn<ContainerTbl, String> colCondition;

    @FXML
    private TableColumn<ContainerTbl, String> colId;

    @FXML
    private TableColumn<ContainerTbl, String> colLocation;

    @FXML
    private TableColumn<ContainerTbl, String> colNo;

    @FXML
    private TableColumn<ContainerTbl, String> colPrice;

    @FXML
    private TableColumn<ContainerTbl, Void> colStatus;

    @FXML
    private Button containerAddBtn;

    @FXML
    private Button containerDeleteBtn;

    @FXML
    private TextField containerNoText;

    @FXML
    private Button containerUpdateBtn;

    @FXML
    private TextField priceText;

    @FXML
    private TextField searchContainerText;

    //========================= Add Container =========================
    
    public void updateSelectedLocation(Integer id) throws SQLException{
        conn = DBConnection.getInstance().getConnection();

        String query = "UPDATE yard_locations SET  "
                + "status=? "
                + "WHERE location_id=?";
        PreparedStatement pstmt = conn.prepareStatement(query);

        pstmt.setString(1, YardSlotStatus.OCCUPIED.getName());
        pstmt.setInt(2, id);

        int result = pstmt.executeUpdate();

        if (result > 0) {
            System.out.println("Yard location(id:"+id+") toggled to \"Occupied\"");
        } else {
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

        pstmt.close();
    }
    
    public void addToStock(int categoryId, String condition) throws SQLException{
        conn = DBConnection.getInstance().getConnection();

        String query = "SELECT stock_id "
                + "FROM inventory_stock "
                + "WHERE category_id = ? "
                + "AND condition_grade = ?";
        
        PreparedStatement pstmt = conn.prepareStatement(query);
        
        pstmt.setInt(1, categoryId);
        pstmt.setString(2, condition);

        ResultSet result = pstmt.executeQuery();
        
        if(result.next()){
            
            String incrementQuery = "UPDATE inventory_stock SET "
                    + "qty_on_hand = qty_on_hand + 1 "
                    + "WHERE stock_id =?";
            
            PreparedStatement pstmt2 = conn.prepareStatement(incrementQuery);
            
            pstmt2.setInt(1, result.getInt("stock_id"));
            
            int result2 = pstmt2.executeUpdate();
            
            if (result2 > 0) {
                System.out.println("inventory_stock updated. Added to qty_on_hand. \nstock_id:"+result.getInt("stock_id"));
            } else {
                System.out.println("inventory_stock qty increment error");
            }

            pstmt2.close();
            
        } else {
            
            String newEntryQuery = "INSERT INTO inventory_stock("
                    + "category_id, condition_grade, qty_on_hand, reorder_level) "
                    + "VALUES(?,?,?,?)";
            
            PreparedStatement pstmt3 = conn.prepareStatement(newEntryQuery);
            
            pstmt3.setInt(1, categoryId);
            pstmt3.setString(2, condition);
            pstmt3.setInt(3, 1);
            pstmt3.setInt(4, 0);
            
            int result2 = pstmt3.executeUpdate();
            
            if (result2 > 0) {
                System.out.println("inventory_stock updated. Added new entry");
            } else {
                System.out.println("inventory_stock new entry adding error");
            }

            pstmt3.close();
        
        }
        
        pstmt.close();
    }
    
    public void addContainer(Container cont) {
        selectedContainer = null;
        
        try {
            conn = DBConnection.getInstance().getConnection();
            conn.setAutoCommit(false);

            String query = "INSERT INTO containers("
                    + "container_no,"
                    + "category_id,"
                    + "location_id,"
                    + "condition_grade,"
                    + "status,"
                    + "purchase_cost,"
                    + "selling_price) "
                    + "VALUES(?,?,?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, cont.getContainerNo());
            pstmt.setInt(2, cont.getCategoryId());
            pstmt.setInt(3, cont.getLocationId());
            pstmt.setString(4, cont.getConditionGrade());
            pstmt.setString(5, cont.getStatus());
            pstmt.setDouble(6, 0); // set purchase_cost defualt 0
            pstmt.setDouble(7, cont.getSellingPrice());

            int result = pstmt.executeUpdate();
            
            try{
                updateSelectedLocation(cont.getLocationId());
                if(cont.getStatus().equals(ContainerStatus.AVAILABLE.getName())){
                    addToStock(cont.getCategoryId(), cont.getConditionGrade());
                }
                
            } catch (SQLException e){
                Notify.showErrorNotification("Error", "Something went wrong!");
                conn.rollback();
                conn.setAutoCommit(true);
                return;
            }

            if (result > 0) {
                Notify.showNotification("Success", "Container Saved Successfully!");
                conn.commit();
                conn.setAutoCommit(true);
                loadLocationComboBox();
                loadContainerTable();
            } else {
                Notify.showErrorNotification("Error", "Something went wrong!");
                conn.rollback();
                conn.setAutoCommit(true);
            }

            pstmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

    }

    @FXML
    void clickContainerAddBtn(ActionEvent event) {
        String containerNo = null;
        int categoryId = 0;
        int locationId = 0;
        String condition = null;
        String status = null;
        double sellingPrice = 0;

        try {
            containerNo = containerNoText.getText().trim();
            categoryId = categoryComboBox.getSelectionModel().getSelectedItem().getCategoryId();
            locationId = locationComboBox.getSelectionModel().getSelectedItem().getLocationId();
            condition = conditionComboBox.getSelectionModel().getSelectedItem().getName();
            status = statusComboBox.getSelectionModel().getSelectedItem().getName();
            sellingPrice = Double.parseDouble(priceText.getText().trim());
        } catch (Exception e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Please fill all fields!");
            return;
        }

        if (!containerNo.matches(CONTAINER_NO_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Container number!");
        } else if (categoryId == 0) {
            Notify.showErrorNotification("Error", "Please select a category!");
        } else if (locationId == 0) {
            Notify.showErrorNotification("Error", "Please select a location!");
        } else if (condition == null) {
            Notify.showErrorNotification("Error", "Please select a condition grade!");
        } else if (status == null) {
            Notify.showErrorNotification("Error", "Please select a status!");
        } else if (sellingPrice == 0) {
            Notify.showErrorNotification("Error", "Please enter the selling price!");
        } else {
            Container containerModel = new Container(
                    0, containerNo, categoryId, locationId, 0, condition, status, 0, sellingPrice
            );
            addContainer(containerModel);
            cleanFields();
        }
    }

    //========================= Update Container =========================

    public void updateContainer(Container cont) {
        Container oldContainer = selectedContainer;

        if (oldContainer == null) {
            Notify.showErrorNotification("Error", "Please select a container!");
            return;
        }

        try {
            conn = DBConnection.getInstance().getConnection();
            conn.setAutoCommit(false);

            String query = "UPDATE containers SET "
                    + "container_no=?, "
                    + "category_id=?, "
                    + "location_id=?, "
                    + "condition_grade=?, "
                    + "status=?, "
                    + "selling_price=? "
                    + "WHERE container_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, cont.getContainerNo());
            pstmt.setInt(2, cont.getCategoryId());
            pstmt.setInt(3, oldContainer.getLocationId());
            pstmt.setString(4, cont.getConditionGrade());
            pstmt.setString(5, cont.getStatus());
            pstmt.setDouble(6, cont.getSellingPrice());
            pstmt.setInt(7, oldContainer.getContainerId());

            int result = pstmt.executeUpdate();

            if (result > 0) {

                if(!(oldContainer.getStatus().equals(cont.getStatus()))){
                    if (oldContainer.getStatus().equals(ContainerStatus.AVAILABLE.getName())) {
                        removeFromStock(
                                oldContainer.getCategoryId(),
                                oldContainer.getConditionGrade()
                        );
                    }

                    if (cont.getStatus().equals(ContainerStatus.AVAILABLE.getName())) {
                        addToStock(
                                cont.getCategoryId(),
                                cont.getConditionGrade()
                        );
                    }
                }
                
                conn.commit();
                conn.setAutoCommit(true);

                Notify.showNotification("Success", "Container Updated Successfully!");

                selectedContainer = null;

                loadLocationComboBox();
                loadContainerTable();

            } else {
                conn.rollback();
                conn.setAutoCommit(true);

                Notify.showErrorNotification("Error", "Something went wrong!");
            }

            pstmt.close();

        } catch (SQLException e) {
            try {
                conn.rollback();
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }
    }
    
    @FXML
    void clickContainerUpdateBtn(ActionEvent event) {
        if (selectedContainer == null) {
            Notify.showErrorNotification("Error", "Please select a container!");
            return;
        }

        String containerNo = null;
        int categoryId = 0;
        Integer locationId = 0;
        String condition = null;
        String status = null;
        double sellingPrice = 0;

        try {
            containerNo = containerNoText.getText().trim();
            categoryId = categoryComboBox.getSelectionModel().getSelectedItem().getCategoryId();
            locationId = selectedContainer.getLocationId();
            condition = conditionComboBox.getSelectionModel().getSelectedItem().getName();
            status = statusComboBox.getSelectionModel().getSelectedItem().getName();
            sellingPrice = Double.parseDouble(priceText.getText().trim());

        } catch (Exception e) {
            Notify.showErrorNotification("Error", "Please fill all fields!");
            return;
        }

        if (!containerNo.matches(CONTAINER_NO_REGEX)) {
            Notify.showErrorNotification("Error", "Invalid Container number!");
        } else if (categoryId == 0) {
            Notify.showErrorNotification("Error", "Please select a category!");
        } else if (locationId == null) {
            Notify.showErrorNotification("Error", "Please select a location!");
        } else if (condition == null) {
            Notify.showErrorNotification("Error", "Please select a condition grade!");
        } else if (status == null) {
            Notify.showErrorNotification("Error", "Please select a status!");
        } else if (sellingPrice <= 0) {
            Notify.showErrorNotification("Error", "Please enter a valid selling price!");
        } else {

            Container containerModel = new Container(
                    selectedContainer.getContainerId(),
                    containerNo,
                    categoryId,
                    locationId,
                    selectedContainer.getPoId(),
                    condition,
                    status,
                    selectedContainer.getPurchaseCost(),
                    sellingPrice
            );

            updateContainer(containerModel);
            cleanFields();
        }
    }

    
    //========================= Delete Container =========================
    
    public void deleteContainer() {
        
        if (selectedContainer == null) {
            Notify.showErrorNotification("Error", "Please select a container!");
            return;
        }

        try {
            conn = DBConnection.getInstance().getConnection();
            conn.setAutoCommit(false);

            String query = "DELETE FROM containers "
                    + "WHERE container_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, selectedContainer.getContainerId());

            int result = pstmt.executeUpdate();

            if (result > 0) {

                String releaseQuery = "UPDATE yard_locations SET "
                        + "status=? "
                        + "WHERE location_id=?";

                PreparedStatement pstmt2 = conn.prepareStatement(releaseQuery);

                pstmt2.setString(1, YardSlotStatus.FREE.getName());
                pstmt2.setInt(2, selectedContainer.getLocationId());

                pstmt2.executeUpdate();
                pstmt2.close();

                if (selectedContainer.getStatus().equals(ContainerStatus.AVAILABLE.getName())) {
                    removeFromStock(
                            selectedContainer.getCategoryId(),
                            selectedContainer.getConditionGrade()
                    );
                }

                conn.commit();
                conn.setAutoCommit(true);

                Notify.showNotification("Success", "Container Deleted Successfully!");

                selectedContainer = null;

                loadLocationComboBox();
                loadContainerTable();

            } else {
                conn.rollback();
                conn.setAutoCommit(true);

                Notify.showErrorNotification("Error", "Something went wrong!");
            }

            pstmt.close();

        } catch (SQLException e) {
            try {
                conn.rollback();
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
            Notify.showErrorNotification("Error", "Something went wrong!");
        }
    }
    
    public void removeFromStock(int categoryId, String condition) throws SQLException {
        conn = DBConnection.getInstance().getConnection();

        String query = "UPDATE inventory_stock SET "
                + "qty_on_hand = qty_on_hand - 1 "
                + "WHERE category_id = ? "
                + "AND condition_grade = ? "
                + "AND qty_on_hand > 0";

        PreparedStatement pstmt = conn.prepareStatement(query);

        pstmt.setInt(1, categoryId);
        pstmt.setString(2, condition);

        int result = pstmt.executeUpdate();

        if (result > 0) {
            System.out.println("inventory_stock updated. Removed from qty_on_hand.");
        } else {
            System.out.println("inventory_stock qty decrement error");
        }

        pstmt.close();
    }
    
    @FXML
    void clickContainerDeleteBtn(ActionEvent event) throws Exception {
        if (selectedContainerTbl == null) {
            Notify.showErrorNotification("Error", "Please select a container!");
            return;
        }

        deleteContainer();
        cleanFields();
    }

    //========================= Search Container =========================

    @FXML
    void typeGetContainerInfo(KeyEvent event) {
        searchCategory();
    }
    
    public void searchCategory() {
        List<Container> catList = new ArrayList<Container>();
        String search = searchContainerText.getText();

        if (!search.isEmpty()) {
            try {

                conn = DBConnection.getInstance().getConnection();

                String query = "SELECT * FROM containers WHERE container_no LIKE ?";

                PreparedStatement pstmt = conn.prepareStatement(query);

                pstmt.setString(1, "%" + search + "%");

                ResultSet result = pstmt.executeQuery();

                while (result.next()) {

                    int id = result.getInt("container_id");
                    String name = result.getString("container_no");
                    int catId = result.getInt("category_id");
                    Integer locId = result.getInt("location_id");
                    Integer poId = result.getInt("po_id");
                    String condition = result.getString("condition_grade");
                    String status = result.getString("status");
                    double pcost = result.getDouble("purchase_cost");
                    double price = result.getDouble("selling_price");
                    
                    Container cat = new Container(
                            id,
                            name,
                            catId,
                            locId,
                            poId, 
                            condition,
                            status, 
                            pcost, 
                            price
                    );
                    catList.add(cat);
                }

                loadSpecificContainerTable(catList);

                pstmt.close();

            } catch (SQLException e) {
                e.printStackTrace();
                Notify.showErrorNotification("Error", "Something went wrong");
            }

        } else if (search.isEmpty()) {
            loadContainerTable();
        }
    }
    
    //========================= Load Container Table =========================
    
    private void loadSpecificContainerTable(List<Container> catList) {
        List<ContainerTbl> catTblList = new ArrayList<ContainerTbl>();

        for (Container c : catList) {
            ContainerTbl catTbl = new ContainerTbl(
                    String.valueOf(c.getContainerId()),
                    c.getContainerNo(),
                    getCategoryName(c.getCategoryId()),
                    c.getConditionGrade(),
                    getBlockCode(c.getLocationId()),
                    c.getStatus(),
                    String.valueOf(c.getSellingPrice())
            );
            catTblList.add(catTbl);
        }

        ObservableList<ContainerTbl> obList = FXCollections.observableArrayList(catTblList);
        containerTable.setItems(obList);
    }
    
    public void loadContainerTable(){
        List<Container> contList = getAllContainers();

        List<ContainerTbl> contTblList = new ArrayList<ContainerTbl>();

        for (Container c : contList) {
            
            if(c.getLocationId() == null){
                ContainerTbl contTbl = new ContainerTbl(
                        String.valueOf(c.getContainerId()),
                        c.getContainerNo(),
                        getCategoryName(c.getCategoryId()),
                        c.getConditionGrade(),
                        " - ",
                        c.getStatus(),
                        String.valueOf(c.getSellingPrice())
                );
                
                contTblList.add(contTbl);
                
            } else {
                ContainerTbl contTbl = new ContainerTbl(
                        String.valueOf(c.getContainerId()),
                        c.getContainerNo(),
                        getCategoryName(c.getCategoryId()),
                        c.getConditionGrade(),
                        getBlockCode(c.getLocationId()),
                        c.getStatus(),
                        String.valueOf(c.getSellingPrice())
                );
                
                contTblList.add(contTbl);
                
            }
            
            
            
        }

        ObservableList<ContainerTbl> obList = FXCollections.observableArrayList(contTblList);
        containerTable.setItems(obList);
    }
    
    public String getCategoryName(int id){
        try{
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
    
    public List<Container> getAllContainers(){
        List<Container> contList = new ArrayList<Container>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM containers";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("container_id"));
                String no = result.getString("container_no");
                int categoryId = Integer.parseInt(result.getString("category_id"));
                
                Integer locationId = null;
                
                if(!(result.getString("location_id") == null)){
                        locationId = Integer.parseInt(result.getString("location_id"));
                } 
                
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
    
    //========================= Load Combo Boxes =========================
    
    private void loadCategoryComboBox() {

        List<ContainerCategory> categoryList = new ArrayList<ContainerCategory>();

        ObservableList<ContainerCategory> categoryObList = FXCollections.observableArrayList();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM container_categories ORDER BY category_name ASC";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("category_id"));
                String name = result.getString("category_name");
                int size = Integer.parseInt(result.getString("size_ft"));
                String type = result.getString("container_type");
                String desc = result.getString("description");

                ContainerCategory cont = new ContainerCategory(
                        id, name, size, type, desc
                );
                categoryList.add(cont);
            }

            categoryObList.addAll(categoryList);

            categoryComboBox.setItems(categoryObList);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }
    
    private void loadLocationComboBox() {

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

            locationComboBox.setItems(locObList);

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
    }

    @FXML
    void clickGetContainerInfo(MouseEvent event) {
        selectedContainerTbl = containerTable.getSelectionModel().getSelectedItem();
        
        try {
            selectedContainer = getContainerById(Integer.parseInt(selectedContainerTbl.getId()));
        } catch (SQLException e) {
            e.printStackTrace();
            Notify.showErrorNotification("Error", "Please select a container!");
            return;
        }
        
        containerNoText.setText(selectedContainer.getContainerNo());
        priceText.setText(String.valueOf(selectedContainer.getSellingPrice()));
        
        for (ConditionGrade grade : ConditionGrade.values()) {
            if(selectedContainer.getConditionGrade().equals(grade.getName())){
                conditionComboBox.getSelectionModel().select(grade);
            }
        }
        
        for (ContainerStatus stat : ContainerStatus.values()) {
            if(selectedContainer.getStatus().equals(stat.getName())){
                statusComboBox.getSelectionModel().select(stat);
            }
        }
        
        for (ContainerCategory cat : categoryComboBox.getItems()) {
            if(cat.getCategoryId() == selectedContainer.getCategoryId()){
                categoryComboBox.getSelectionModel().select(cat);
                break;
            }
        }
        
        locationComboBox.setDisable(true);
        categoryComboBox.setDisable(true);
    }
    
    public Container getContainerById(int id) throws SQLException {

        conn = DBConnection.getInstance().getConnection();

        String query = "SELECT * FROM containers WHERE container_id=?";

        PreparedStatement pstmt = conn.prepareStatement(query);

        pstmt.setInt(1, id);

        ResultSet result = pstmt.executeQuery();

        Container container = null;

        if (result.next()) {

            container = new Container(
                    result.getInt("container_id"),
                    result.getString("container_no"),
                    result.getInt("category_id"),
                    result.getInt("location_id"),
                    result.getInt("po_id"),
                    result.getString("condition_grade"),
                    result.getString("status"),
                    result.getDouble("purchase_cost"),
                    result.getDouble("selling_price")
            );

        }

        pstmt.close();

        return container;
    }
    
    //========================= Reset =========================
    
    @FXML
    void clickClearBtn(ActionEvent event) {
        cleanFields();
    }
    
    private void cleanFields() {
        containerNoText.setText("");
        priceText.setText("");
        categoryComboBox.getSelectionModel().clearSelection();
        conditionComboBox.getSelectionModel().clearSelection();
        locationComboBox.getSelectionModel().clearSelection();
        statusComboBox.getSelectionModel().clearSelection();
        locationComboBox.setDisable(false);
        categoryComboBox.setDisable(false);
    }
}
