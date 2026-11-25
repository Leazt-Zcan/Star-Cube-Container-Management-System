package lk.ijse.containermanagementsystem.controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import lk.ijse.containermanagementsystem.db.DBConnection;

public class DashboardController implements Initializable {
    
    Connection conn;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        welcomeLabel.setText("Welcome, " + LoginController.loginUser.getFullName()+"!");
        updateStockCount();
        updateLowCategoryCount();
    }
    
    @FXML
    private Label stockCountLabel;
    
    @FXML
    private Label welcomeLabel;
    
    @FXML
    private Label lowCountText;
    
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
    
}
