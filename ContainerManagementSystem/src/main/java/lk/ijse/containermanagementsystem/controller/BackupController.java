package lk.ijse.containermanagementsystem.controller;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.containermanagementsystem.controller.helper.Notify;
import lk.ijse.containermanagementsystem.model.table.BackupLogTbl;
import lk.ijse.containermanagementsystem.db.DBConnection;
import lk.ijse.containermanagementsystem.controller.LoginController;


public class BackupController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colDateTime.setCellValueFactory(new PropertyValueFactory<>("dateTime"));
        colPath.setCellValueFactory(new PropertyValueFactory<>("filePath"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colResult.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadBackupLogTable();
    }
    
    @FXML
    private TableView<BackupLogTbl> backupLogTbl;

    @FXML
    private TableColumn<BackupLogTbl, String> colDateTime;

    @FXML
    private TableColumn<BackupLogTbl, String> colId;

    @FXML
    private TableColumn<BackupLogTbl, String> colPath;

    @FXML
    private TableColumn<BackupLogTbl, String> colResult;

    @FXML
    private TableColumn<BackupLogTbl, String> colUsername;
    
    @FXML
    private Button backupBtn;
     
    @FXML
    private Button restoreBtn;
    
    @FXML
    private TextField folderPathText;

    @FXML
    private TextField sqlFilePathText;

    private String generateBackupFileName() {

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");

        return "sccbak_"+LocalDateTime.now().format(formatter) + ".sql";
    }
    
    public void loadBackupLogTable() {

        String sql = "SELECT bl.backup_id, "
                + "bl.backup_date, "
                + "u.username, "
                + "bl.file_path, "
                + "bl.status "
                + "FROM backup_log bl "
                + "INNER JOIN users u ON bl.user_id = u.user_id "
                + "ORDER BY bl.backup_date DESC";

        List<BackupLogTbl> backupList = new ArrayList<>();

        try {

            Connection conn = DBConnection.getInstance().getConnection();

            PreparedStatement pstm = conn.prepareStatement(sql);

            ResultSet rs = pstm.executeQuery();

            DateTimeFormatter formatter
                    = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            while (rs.next()) {

                String id = String.valueOf(rs.getInt("backup_id"));

                String dateTime = rs.getTimestamp("backup_date")
                        .toLocalDateTime()
                        .format(formatter);

                String username = rs.getString("username");

                String filePath = rs.getString("file_path");

                String status = rs.getString("status");

                BackupLogTbl backup = new BackupLogTbl(
                        id,
                        dateTime,
                        username,
                        filePath,
                        status
                );

                backupList.add(backup);
            }

            backupLogTbl.setItems(
                    FXCollections.observableArrayList(backupList)
            );

            rs.close();
            pstm.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    void clickChooseBackupFolder(MouseEvent event) {
        DirectoryChooser directoryChooser = new DirectoryChooser();

        directoryChooser.setTitle("Choose Backup Directory");

        File selectedDirectory = directoryChooser.showDialog(
                folderPathText.getScene().getWindow()
        );

        if (selectedDirectory != null) {
            folderPathText.setText(selectedDirectory.getAbsolutePath());
        }
    }
    
    private boolean saveBackupLog(String filePath, String status) {

        String sql = "INSERT INTO backup_log "
                + "(user_id, file_path, status, backup_date) "
                + "VALUES (?, ?, ?, ?)";

        try {

            Connection conn = DBConnection.getInstance().getConnection();

            PreparedStatement pstm = conn.prepareStatement(sql);

            pstm.setInt(1, LoginController.loginUser.getUserId());
            pstm.setString(2, filePath);
            pstm.setString(3, status);
            pstm.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));

            return pstm.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @FXML
    void clickChooseRestoreFile(MouseEvent event) {
        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Choose SQL Backup File");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("SQL Files", "*.sql")
        );

        File selectedFile = fileChooser.showOpenDialog(
                sqlFilePathText.getScene().getWindow()
        );

        if (selectedFile != null) {
            sqlFilePathText.setText(selectedFile.getAbsolutePath());
        }
    }

    @FXML
    void clickBackupBtn(ActionEvent event) {
        String directoryPath = folderPathText.getText();

        if (directoryPath == null || directoryPath.trim().isEmpty()) {
            Notify.showErrorNotification(
                    "Backup",
                    "Please choose a backup directory!"
            );
            return;
        }

        File directory = new File(directoryPath);

        if (!directory.exists() || !directory.isDirectory()) {
            Notify.showErrorNotification(
                    "Backup",
                    "Invalid backup directory!"
            );
            return;
        }

        String backupPath = directoryPath + File.separator
                + generateBackupFileName();

        boolean isSuccessful = backupDatabase(backupPath);

        if (isSuccessful) {

            saveBackupLog(backupPath, "SUCCESS");

            Notify.showNotification(
                    "Backup",
                    "Database backup completed successfully!"
            );

        } else {

            saveBackupLog(backupPath, "FAILED");

            Notify.showErrorNotification(
                    "Backup",
                    "Database backup failed!"
            );
        }

        loadBackupLogTable();
    }
    
    
    @FXML
    void clickRestoreBtn(ActionEvent event) {
        String backupPath = sqlFilePathText.getText();

        if (backupPath == null || backupPath.trim().isEmpty()) {
            Notify.showErrorNotification(
                    "Restore",
                    "Please choose a backup SQL file!"
            );
            return;
        }

        boolean isSuccessful = restoreDatabase(backupPath);

        if (isSuccessful) {

            saveBackupLog(backupPath, "RESTORE SUCCESS");

            Notify.showNotification(
                    "Restore",
                    "Database restored successfully!"
            );

        } else {

            saveBackupLog(backupPath, "RESTORE FAILED");

            Notify.showErrorNotification(
                    "Restore",
                    "Database restore failed!"
            );
        }

        loadBackupLogTable();
    }

    public static boolean backupDatabase(String backupPath) {

        String username = "root";
        String password = "leazt";
        String database = "StarCubeContainers";

        String mysqldump = "mysqldump";

        ProcessBuilder processBuilder = new ProcessBuilder(
                mysqldump,
                "-u" + username,
                "-p" + password,
                "--databases",
                database,
                "--set-gtid-purged=OFF",
                "--result-file=" + backupPath
        );

        processBuilder.redirectErrorStream(true);

        try {
            Process process = processBuilder.start();

            StringBuilder output = new StringBuilder();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    output.append(line).append("\n");
                }
            }

            int exitCode = process.waitFor();

            if (exitCode == 0) {
                System.out.println("Database backup successful!");
                return true;
            } else {
                System.out.println("Backup failed: " + output);
                return false;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();

            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            return false;
        }
    }
    
    public static boolean restoreDatabase(String backupPath) {

        String username = "root";
        String password = "leazt";
        String database = "StarCubeContainers";

        File backupFile = new File(backupPath);

        if (!backupFile.exists() || !backupFile.isFile()) {
            System.out.println("Backup file does not exist!");
            return false;
        }

        ProcessBuilder processBuilder = new ProcessBuilder(
                "mysql",
                "-u" + username,
                "-p" + password
        );

        processBuilder.redirectErrorStream(true);

        try {
            Process process = processBuilder.start();

            // Send SQL backup file to MySQL
            try (var outputStream = process.getOutputStream(); var inputStream = new java.io.FileInputStream(backupFile)) {

                inputStream.transferTo(outputStream);
            }

            // Read MySQL output
            StringBuilder output = new StringBuilder();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    output.append(line).append("\n");
                }
            }

            int exitCode = process.waitFor();

            if (exitCode == 0) {
                System.out.println("Database restored successfully!");
                return true;
            } else {
                System.out.println("Restore failed: " + output);
                return false;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();

            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            return false;
        }
    }
    
}
