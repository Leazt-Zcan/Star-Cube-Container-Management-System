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
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import lk.ijse.containermanagementsystem.ContainerManagementSystem;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.model.ContainerCategory;
import lk.ijse.containermanagementsystem.model.Supplier;
import lk.ijse.containermanagementsystem.model.enums.ConditionGrade;
import lk.ijse.containermanagementsystem.model.enums.OrderStatus;
import lk.ijse.containermanagementsystem.model.enums.PaymentMethod;
import lk.ijse.containermanagementsystem.model.table.OrderLinesTbl;

public class NewPurchaseController implements Initializable {
    
    Connection conn;
    
    private final String QTY_REGEX = "^[1-9][0-9]*$";
    private final String PRICE_REGEX = "^(?!0+(\\.0{1,2})?$)[0-9]+(\\.[0-9]{1,2})?$";
    
    private double totalAmount = 0.0;
    
    private List<OrderLinesTbl> orderLinesTblList = new ArrayList<>();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCondition.setCellValueFactory(new PropertyValueFactory<>("condition"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colUnitCost.setCellValueFactory(new PropertyValueFactory<>("unitCost"));
        colLineTotal.setCellValueFactory(new PropertyValueFactory<>("lineTotal"));
        loadCategoryComboBox();
        conditionComboBox.getItems().addAll(ConditionGrade.values());
    }
    
    @FXML
    private Button backBtn;

    @FXML
    private AnchorPane subPane;

    @FXML
    void clickBackBtn(ActionEvent event) throws IOException {
        loadFxml("Purchase");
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
    
    //====================== Implementation ======================
    
    @FXML
    private Button addLineBtn;

    @FXML
    private TextField amountText;

    @FXML
    private Button cancelBtn;

    @FXML
    private ComboBox<ContainerCategory> categoryComboBox;

    @FXML
    private TableView<OrderLinesTbl> orderLinesTable;
    
    @FXML
    private TableColumn<OrderLinesTbl, String> colCategory;

    @FXML
    private TableColumn<OrderLinesTbl, String> colCondition;

    @FXML
    private TableColumn<OrderLinesTbl, Double> colLineTotal;

    @FXML
    private TableColumn<OrderLinesTbl, Integer> colQty;

    @FXML
    private TableColumn<OrderLinesTbl, Double> colUnitCost;

    @FXML
    private ComboBox<ConditionGrade> conditionComboBox;

    @FXML
    private ComboBox<PaymentMethod> methodComboBox;

    @FXML
    private TextField orderDateTExt;

    @FXML
    private TextField poNoText;

    @FXML
    private ComboBox<OrderStatus> purchaseStatusBox;

    @FXML
    private TextField qtyText;

    @FXML
    private Button saveOrderBtn;

    @FXML
    private ComboBox<Supplier> supplierComboBox;

    @FXML
    private Text totalLabel;

    @FXML
    private TextField unitCostText;

    @FXML
    void clickAddLineBtn(ActionEvent event) {
        String category = categoryComboBox.getSelectionModel().getSelectedItem().getCategoryName();
        String condition = conditionComboBox.getSelectionModel().getSelectedItem().getName();
        String qty = qtyText.getText();
        String unitCost = unitCostText.getText();
        
        if(qty.matches(QTY_REGEX) && unitCost.matches(PRICE_REGEX)){
            int qtyInt = Integer.parseInt(qty);
            double uCost = Double.parseDouble(unitCost);
            
            OrderLinesTbl oLinesTbl = new OrderLinesTbl(
                    category,
                    condition,
                    qtyInt,
                    uCost,
                    qtyInt * uCost            
            );
            
            orderLinesTblList.add(oLinesTbl);
            loadOrderLinesTbl();
            cleanOrderLineForm();
            
            totalAmount += qtyInt * uCost;
            totalLabel.setText(String.valueOf(totalAmount));
        }
    }
    
    private void loadOrderLinesTbl(){
        ObservableList<OrderLinesTbl> obList = FXCollections.observableArrayList(orderLinesTblList);
        orderLinesTable.setItems(obList);
    }

    @FXML
    void clickCancelBtn(ActionEvent event) {
        orderLinesTblList.clear();
        cleanOrderLineForm();
        loadOrderLinesTbl();
        totalAmount = 0;
        totalLabel.setText(String.valueOf(totalAmount));
    }

    @FXML
    void clickSaveOrderBtn(ActionEvent event) {

    }

    private void cleanOrderLineForm() {
        categoryComboBox.getSelectionModel().clearSelection();
        conditionComboBox.getSelectionModel().clearSelection();
        qtyText.clear();
        unitCostText.clear();
    }
    
    
    //====================== Load Combo Boxes ======================
    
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
}
