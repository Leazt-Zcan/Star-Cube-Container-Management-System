package lk.ijse.containermanagementsystem.controller;

import java.net.URL;
import java.util.ResourceBundle;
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
import lk.ijse.containermanagementsystem.model.enums.ContainerSize;
import lk.ijse.containermanagementsystem.model.enums.ContainerType;
import lk.ijse.containermanagementsystem.model.table.ContCategoryTbl;
import org.controlsfx.control.Notifications;

public class ContCategoryController implements Initializable {
    
    ContCategoryTbl selectedCategory = null;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSize.setCellValueFactory(new PropertyValueFactory<>("size"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        
        
        contTypeComboBox.getItems().addAll(ContainerType.values());
        sizeComboBox.getItems().addAll(ContainerSize.values());
    }

    //========================= Container Table =========================
    
    @FXML
    private TableView<ContCategoryTbl> containerTable;
    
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
    private Button containerAddBtn;

    @FXML
    private Button containerDeleteBtn;

    @FXML
    private TextField containerNameText;

    @FXML
    private Button containerUpdateBtn;

    @FXML
    private TextField searchContainerText;

    @FXML
    private ComboBox<ContainerSize> sizeComboBox;
    
    @FXML
    private Button clearBtn;

    @FXML
    void clickContainerAddBtn(ActionEvent event) {

    }

    @FXML
    void clickContainerDeleteBtn(ActionEvent event) {

    }

    @FXML
    void clickContainerUpdateBtn(ActionEvent event) {

    }

    @FXML
    void selectContainerTypeBox(ActionEvent event) {
        descriptionText.setText(contTypeComboBox.getSelectionModel().getSelectedItem().getDescription());
    }


    @FXML
    void typeSearchContainer(KeyEvent event) {

    }
    
    @FXML
    void clickClearBtn(ActionEvent event) {
        cleanFields();
        if(selectedCategory != null){
            selectedCategory = null;
        } 
    }
    private void cleanFields() {
        containerNameText.setText("");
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
