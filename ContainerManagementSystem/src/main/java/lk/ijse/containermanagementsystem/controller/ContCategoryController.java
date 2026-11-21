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
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.ContainerCategory;
import lk.ijse.containermanagementsystem.model.enums.ContainerSize;
import lk.ijse.containermanagementsystem.model.enums.ContainerType;
import lk.ijse.containermanagementsystem.model.table.ContCategoryTbl;
import org.controlsfx.control.Notifications;

public class ContCategoryController implements Initializable {
    
    ContCategoryTbl selectedCategory = null;
    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSize.setCellValueFactory(new PropertyValueFactory<>("size"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        
        loadCategoryTable();
        contTypeComboBox.getItems().addAll(ContainerType.values());
        sizeComboBox.getItems().addAll(ContainerSize.values());
    }

    //========================= Container Category Table =========================
    
    @FXML
    private TableView<ContCategoryTbl> categoryTable;
    
    @FXML
    private TableColumn<ContCategoryTbl, String> colCategory;

    @FXML
    private TableColumn<ContCategoryTbl, String> colDescription;

    @FXML
    private TableColumn<ContCategoryTbl, String> colId;

    @FXML
    private TableColumn<ContCategoryTbl, String> colSize;

    @FXML
    private TableColumn<ContCategoryTbl, String> colType;
    
    @FXML
    private ComboBox<ContainerType> contTypeComboBox;
    
    @FXML
    private TextField descriptionText;

    @FXML
    private Button categoryAddBtn;

    @FXML
    private Button categoryDeleteBtn;

    @FXML
    private TextField categoryNameText;

    @FXML
    private Button categoryUpdateBtn;

    @FXML
    private TextField searchCategoryText;

    @FXML
    private ComboBox<ContainerSize> sizeComboBox;
    
    @FXML
    private Button clearBtn;

    @FXML
    void selectContainerTypeBox(ActionEvent event) {
        descriptionText.setText(contTypeComboBox.getSelectionModel().getSelectedItem().getDescription());
    }

    //========================= Search Container Category =========================
    
    public void searchCategory() {
        List<ContainerCategory> catList = new ArrayList<ContainerCategory>();
        String search = searchCategoryText.getText();

        if (!search.isEmpty()) {
            try {

                conn = DBConnection.getInstance().getConnection();

                String query = "SELECT * FROM container_categories WHERE category_name LIKE ?";

                PreparedStatement pstmt = conn.prepareStatement(query);

                pstmt.setString(1, "%" +search+ "%");

                ResultSet result = pstmt.executeQuery();

                while (result.next()) {

                    int id = Integer.parseInt(result.getString("category_id"));
                    String name = result.getString("category_name");
                    int size = Integer.parseInt(result.getString("size_ft"));
                    String type = result.getString("container_type");
                    String desc = result.getString("description");

                    ContainerCategory cat = new ContainerCategory(
                            id, name, size, type, desc
                    );
                    catList.add(cat);
                }

                loadSpecificCategoryTable(catList);

                pstmt.close();

            } catch (SQLException e) {
                e.printStackTrace();
                showErrorNotification("Error", "Something went wrong");
            }

        } else if (search.isEmpty()) {
            loadCategoryTable();
        }
    }
    
    @FXML
    void typeSearchCategory(KeyEvent event) {
        searchCategory();
    }
    
    //========================= Add Container Category =========================
    
    public void addCategory(ContainerCategory cat) {
        selectedCategory = null;

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "INSERT INTO "
                    + "container_categories(category_name, size_ft, container_type, description) "
                    + "VALUES(?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, cat.getCategoryName());
            pstmt.setInt(2, cat.getSizeFt());
            pstmt.setString(3, cat.getContainerType());
            pstmt.setString(4, cat.getDescription());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                showNotification("Success", "Container Category Saved Successfully!");
                loadCategoryTable();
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
    void clickCategoryAddBtn(ActionEvent event) {
        String catName = null;
        int catSize = 0;
        String catType = null;
        String catDesc = null;
        
        try {
            catName = categoryNameText.getText().trim();
            catSize = sizeComboBox.getSelectionModel().getSelectedItem().getSize();
            catType = contTypeComboBox.getSelectionModel().getSelectedItem().getName();
            catDesc = descriptionText.getText().trim();
        }catch(Exception e){
            e.printStackTrace();
            showErrorNotification("Error", "Size and Type must be selected!");
        }

        if(catName.isEmpty() || catName == null){
            showErrorNotification("Error", "Category Name cannot be empty!");
        } else if(catSize == 0) {
            showErrorNotification("Error", "Please select a size!");
        } else if(catType == null){
            showErrorNotification("Error", "Please select a type!");
        } else if(catDesc.isEmpty() || catDesc == null){
            showErrorNotification("Error", "Description cannot be empty!");
        } else {
            ContainerCategory categoryModel = new ContainerCategory(
                    0, catName, catSize, catType, catDesc
            );
            addCategory(categoryModel);
            cleanFields();
        }    
    }

    //========================= Update Container Category =========================

    public void updateCategory(ContainerCategory cat) {
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "UPDATE container_categories SET "
                    + "category_name=?, size_ft=?, container_type=?, description=? "
                    + "WHERE category_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, cat.getCategoryName());
            pstmt.setInt(2, cat.getSizeFt());
            pstmt.setString(3, cat.getContainerType());
            pstmt.setString(4, cat.getDescription());
            pstmt.setInt(5, cat.getCategoryId());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                showNotification("Success", "Category Updated Successfully!");
                loadCategoryTable();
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
    void clickCategoryUpdateBtn(ActionEvent event) {
        
        if(selectedCategory == null){
            showErrorNotification("Error", "Please select a valid category.");
            return;
        }
        
        int id = Integer.parseInt(selectedCategory.getId());
        String catName = null;
        int catSize = 0;
        String catType = null;
        String catDesc = null;

        try {
            catName = categoryNameText.getText().trim();
            catSize = sizeComboBox.getSelectionModel().getSelectedItem().getSize();
            catType = contTypeComboBox.getSelectionModel().getSelectedItem().getName();
            catDesc = descriptionText.getText().trim();
        } catch (Exception e) {
            e.printStackTrace();
            showErrorNotification("Error", "Size and Type must be selected!");
        }

        if(id == 0){
            showErrorNotification("Error", "Invalid Category!");
        } else if (catName.isEmpty() || catName == null) {
            showErrorNotification("Error", "Category Name cannot be empty!");
        } else if (catSize == 0) {
            showErrorNotification("Error", "Please select a size!");
        } else if (catType == null) {
            showErrorNotification("Error", "Please select a type!");
        } else if (catDesc.isEmpty() || catDesc == null) {
            showErrorNotification("Error", "Description cannot be empty!");
        } else {
            ContainerCategory categoryModel = new ContainerCategory(
                    id, catName, catSize, catType, catDesc
            );
            updateCategory(categoryModel);
            cleanFields();
            selectedCategory = null;
        }
    }

    //========================= Delete Container Category =========================
    
    public void deleteSupplier(String id) {
        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "DELETE FROM container_categories WHERE category_id=?";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, id);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                showNotification("Success", "Category Deleted Successfully!");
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
    void clickCategoryDeleteBtn(ActionEvent event) {
        if (selectedCategory == null) {
            showErrorNotification("Error", "Please select a valid supplier.");
            return;
        }

        String catID = selectedCategory.getId();

        deleteSupplier(catID);
        cleanFields();
        selectedCategory = null;
        loadCategoryTable();
    }
    
    //========================= Load Container Table =========================
    private void loadSpecificCategoryTable(List<ContainerCategory> catList) {
        List<ContCategoryTbl> catTblList = new ArrayList<ContCategoryTbl>();

        for (ContainerCategory c : catList) {
            ContCategoryTbl catTbl = new ContCategoryTbl(
                    String.valueOf(c.getCategoryId()),
                    c.getCategoryName(),
                    String.valueOf(c.getSizeFt()),
                    c.getContainerType(),
                    c.getDescription()
            );
            catTblList.add(catTbl);
        }

        ObservableList<ContCategoryTbl> obList = FXCollections.observableArrayList(catTblList);
        categoryTable.setItems(obList);
    }

    private void loadCategoryTable() {
        List<ContainerCategory> catList = getAllCategories();

        List<ContCategoryTbl> catTblList = new ArrayList<ContCategoryTbl>();

        for (ContainerCategory c : catList) {
            ContCategoryTbl catTbl = new ContCategoryTbl(
                    String.valueOf(c.getCategoryId()),
                    c.getCategoryName(),
                    String.valueOf(c.getSizeFt()),
                    c.getContainerType(),
                    c.getDescription()
            );
            catTblList.add(catTbl);
        }

        ObservableList<ContCategoryTbl> obList = FXCollections.observableArrayList(catTblList);
        categoryTable.setItems(obList);
    }

    public List<ContainerCategory> getAllCategories() {

        List<ContainerCategory> catList = new ArrayList<ContainerCategory>();

        try {

            conn = DBConnection.getInstance().getConnection();

            String query = "SELECT * FROM container_categories";

            Statement stmt = conn.createStatement();

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                int id = Integer.parseInt(result.getString("category_id"));
                String name = result.getString("category_name");
                int size = Integer.parseInt(result.getString("size_ft"));
                String type = result.getString("container_type");
                String desc = result.getString("description");

                ContainerCategory cat = new ContainerCategory(
                        id, name, size, type, desc
                );
                catList.add(cat);
            }

            stmt.close();

        } catch (SQLException e) {
            e.printStackTrace();
            showErrorNotification("Error", "Something went wrong!");
        }

        return catList;

    }
    
    @FXML
    void clickGetCategoryInfo(MouseEvent event) {
        selectedCategory = categoryTable.getSelectionModel().getSelectedItem();
        categoryNameText.setText(selectedCategory.getName());
        descriptionText.setText(selectedCategory.getDescription());

        for (ContainerType type : ContainerType.values()) {
            if(selectedCategory.getType().equals(type.getName())){
                contTypeComboBox.getSelectionModel().select(type);
            }
        }
        
        for (ContainerSize size : ContainerSize.values()) {
            if(selectedCategory.getSize().equals(String.valueOf(size.getSize()))){
                sizeComboBox.getSelectionModel().select(size);
            }
        }
                
    }


    //========================= Reset =========================
    
    @FXML
    void clickClearBtn(ActionEvent event) {
        cleanFields();
        if(selectedCategory != null){
            selectedCategory = null;
        } 
    }
    private void cleanFields() {
        categoryNameText.setText("");
        descriptionText.setText("");
        contTypeComboBox.getSelectionModel().clearSelection();
        sizeComboBox.getSelectionModel().clearSelection();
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
