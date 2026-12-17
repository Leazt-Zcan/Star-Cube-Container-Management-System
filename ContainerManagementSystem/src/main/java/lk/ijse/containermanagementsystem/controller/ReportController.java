package lk.ijse.containermanagementsystem.controller;

import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.util.StringConverter;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.db.DBConnection;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;
import net.sf.jasperreports.engine.*;

public class ReportController implements Initializable {

    private LocalDateTime dateTime;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        fromDatePicker.setConverter(new StringConverter<LocalDate>() {

            @Override
            public String toString(LocalDate date) {
                return date != null ? formatter.format(date) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                if (string == null || string.isBlank()) {
                    return null;
                }
                return LocalDate.parse(string, formatter);
            }
        });
        
        toDatePicker.setConverter(new StringConverter<LocalDate>() {

            @Override
            public String toString(LocalDate date) {
                return date != null ? formatter.format(date) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                if (string == null || string.isBlank()) {
                    return null;
                }
                return LocalDate.parse(string, formatter);
            }
        });
    }
    
    @FXML
    private Button exportPdfBtn;
    
    @FXML
    private Button generateBtn;

    @FXML
    private ToggleGroup reportGroup;
    
    @FXML
    private ToggleButton forecastBtn;

    @FXML
    private DatePicker fromDatePicker;

    @FXML
    private ToggleButton invReportBtn;

    @FXML
    private ToggleButton purchaseReportBtn;

    @FXML
    private ToggleButton salesReportBtn;

    @FXML
    private DatePicker toDatePicker;

    @FXML
    void clickGenerateBtn(ActionEvent event) {
        printInventoryReport(LoginController.loginUser.getFullName());
    }
    
    @FXML
    void clickExportPdfBtn(ActionEvent event) {
        generateInventoryReport();
    }

    
    private void printInventoryReport(String username){
        try {

            Connection conn = DBConnection.getInstance().getConnection();

            InputStream inputStream = getClass().getResourceAsStream("/reports/Inventory_report.jrxml");

            JasperReport jr = JasperCompileManager.compileReport(inputStream);
            
            Map<String, Object> params = new HashMap<>();
            params.put("GEN_BY", username);
            
            JasperPrint jp = JasperFillManager.fillReport(jr, params, conn);

            JasperViewer.viewReport(jp, false);

        } catch (Exception e) {
            Notify.showErrorNotification("Error", "Something went wrong!");
        }

    }
    
    public void generateInventoryReport() {
        try {
            Connection conn = DBConnection.getInstance().getConnection();

            String reportPath = "src/main/resources/reports/Inventory_report.jrxml";

            JasperReport jasperReport = JasperCompileManager.compileReport(reportPath);

            Map<String, Object> params = new HashMap<>();
            params.put("GEN_BY", LoginController.loginUser.getFullName());
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(
                            jasperReport,
                            params,
                            conn
                    );
            
            dateTime = LocalDateTime.now();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss");

            JasperExportManager.exportReportToPdfFile(
                    jasperPrint, "InventoryReport_"+dateTime.format(formatter)+".pdf"
            );

            System.out.println("PDF generated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
