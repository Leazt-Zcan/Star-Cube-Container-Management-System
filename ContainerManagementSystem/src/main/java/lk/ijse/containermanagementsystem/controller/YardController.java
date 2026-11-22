package lk.ijse.containermanagementsystem.controller;

import java.net.URL;
import java.sql.Connection;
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
import lk.ijse.containermanagementsystem.model.enums.YardSlotStatus;
import lk.ijse.containermanagementsystem.model.table.LocationTbl;
import org.controlsfx.control.Notifications;

public class YardController implements Initializable {
    
    LocationTbl selectedLocation = null;
    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCapacity.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        colSlot.setCellValueFactory(new PropertyValueFactory<>("slot"));
        colBlockCode.setCellValueFactory(new PropertyValueFactory<>("blockCode"));
        colZone.setCellValueFactory(new PropertyValueFactory<>("zone"));
        
        blockStatusBox.getItems().addAll(YardSlotStatus.values());
        blockStatusBox.getSelectionModel().select(YardSlotStatus.FREE);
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
    private TextField zoneText;

    //========================= Add Location =========================
    
    @FXML
    void clickAddLocationBtn(ActionEvent event) {

    }
    
    //========================= Update Location =========================

    @FXML
    void clickUpdateLocationBtn(ActionEvent event) {

    }
    
    //========================= Delete Location =========================

    @FXML
    void clickDeleteLocationBtn(ActionEvent event) {

    }
    
    //========================= Search Location Table =========================

    @FXML
    void typeGetSearchLocation(KeyEvent event) {

    }
    
    //========================= Load Location Table =========================



    @FXML
    void selectBlockStatusBox(ActionEvent event) {

    }

    //========================= Reset =========================

    @FXML
    void clickClearBtn(ActionEvent event) {
        clearFeilds();
    }
    
    public void clearFeilds(){
        blockCodeText.setText("");
        capacityText.setText("");
        slotNoText.setText("");
        zoneText.setText("");
        blockStatusBox.getSelectionModel().select(YardSlotStatus.FREE);
    }
        
}