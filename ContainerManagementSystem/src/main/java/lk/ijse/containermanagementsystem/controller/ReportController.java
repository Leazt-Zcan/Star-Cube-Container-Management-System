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
        
        generateBtn.setDisable(true);
        exportPdfBtn.setDisable(true);
        fromDatePicker.setDisable(true);
        toDatePicker.setDisable(true);

        reportGroup.selectedToggleProperty().addListener(
                (observable, oldValue, newValue) -> {

                    generateBtn.setDisable(newValue == null);
                    exportPdfBtn.setDisable(newValue == null);

                    boolean requiresDateRange
                    = newValue == salesReportBtn
                    || newValue == purchaseReportBtn;

                    fromDatePicker.setDisable(!requiresDateRange);
                    toDatePicker.setDisable(!requiresDateRange);
                });
        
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
        String reportName = getSelectedReport();

        if (reportName == null) {
            Notify.showErrorNotification("Error", "Please select a report!");
            return;
        }

        if (!validateDateRange(reportName)) {
            return;
        }

        try {
            JasperPrint jp = createReport(reportName);

            JasperViewer.viewReport(jp, false);

        } catch (Exception e) {
            e.printStackTrace();

            Notify.showErrorNotification("Error", "Failed to generate report!");
        }
    }
    
    @FXML
    void clickExportPdfBtn(ActionEvent event) {
        String reportName = getSelectedReport();

        if (reportName == null) {
            Notify.showErrorNotification("Error", "Please select a report!");
            return;
        }

        if (!validateDateRange(reportName)) {
            return;
        }

        try {
            JasperPrint jp = createReport(reportName);

            dateTime = LocalDateTime.now();

            DateTimeFormatter formatter
                    = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss");

            String fileName = reportName + "_"
                    + dateTime.format(formatter) + ".pdf";

            JasperExportManager.exportReportToPdfFile(jp, fileName);

            System.out.println("PDF generated successfully!");

        } catch (Exception e) {
            e.printStackTrace();

            Notify.showErrorNotification("Error", "Failed to export report!");
        }
    }

    private String getSelectedReport() {

        if (reportGroup.getSelectedToggle() == invReportBtn) {
            return "Inventory_report";

        } else if (reportGroup.getSelectedToggle() == salesReportBtn) {
            return "Sales_report";

        } else if (reportGroup.getSelectedToggle() == purchaseReportBtn) {
            return "Purchase_report";

        } else if (reportGroup.getSelectedToggle() == forecastBtn) {
            return "Forecast_report";
        }

        return null;
    }
    
    private JasperPrint createReport(String reportName) throws Exception {

        Connection conn = DBConnection.getInstance().getConnection();

        InputStream inputStream = getClass().getResourceAsStream(
                "/reports/" + reportName + ".jrxml");

        JasperReport jr = JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();

        params.put("GEN_BY", LoginController.loginUser.getFullName());

        if (reportName.equals("Sales_report") || reportName.equals("Purchase_report")) {

            params.put("START_DATE", java.sql.Date.valueOf(fromDatePicker.getValue()));

            params.put("END_DATE", java.sql.Date.valueOf(toDatePicker.getValue()));
        }

        return JasperFillManager.fillReport(jr, params, conn);
    }
    
    private boolean validateDateRange(String reportName) {

        if (reportName.equals("Sales_report")
                || reportName.equals("Purchase_report")) {

            LocalDate from = fromDatePicker.getValue();
            LocalDate to = toDatePicker.getValue();

            if (from == null || to == null) {
                Notify.showErrorNotification("Error", "Please select both dates!");
                return false;
            }

            if (from.isAfter(to)) {
                Notify.showErrorNotification("Error", "Invalid date range!");
                return false;
            }
        }

        return true;
    }
    
}
