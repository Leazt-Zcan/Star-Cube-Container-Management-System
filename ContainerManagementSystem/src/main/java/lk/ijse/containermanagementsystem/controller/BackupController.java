package lk.ijse.containermanagementsystem.controller;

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
import lk.ijse.containermanagementsystem.controller.helper.Notify;


public class BackupController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    
    }
    
     @FXML
    private Button backupBtn;
     
    @FXML
    private Button restoreBtn;

    @FXML
    void clickBackupBtn(ActionEvent event) {
        String backupPath = "/home/leazt/container_backup.sql";

        boolean isSuccessful
                = backupDatabase(backupPath);

        if (isSuccessful) {
            Notify.showNotification("Backup",
                    "Database backup completed successfully!");
        } else {
            Notify.showErrorNotification("Backup",
                    "Database backup failed!");
        }
    }
    
    
    @FXML
    void clickRestoreBtn(ActionEvent event) {
        restoreDatabase("/home/leazt/container_backup.sql");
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
