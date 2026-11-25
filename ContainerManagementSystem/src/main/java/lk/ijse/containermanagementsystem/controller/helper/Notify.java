package lk.ijse.containermanagementsystem.controller.helper;

import javafx.geometry.Pos;
import org.controlsfx.control.Notifications;

public class Notify {
    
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