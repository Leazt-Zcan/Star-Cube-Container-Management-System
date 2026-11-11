package lk.ijse.containermanagementsystem;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ContainerManagementSystem extends Application {
    private static Scene scene;

    public static Scene getScene() {
        return scene;
    }
    

    @Override
    public void start(Stage stage) throws Exception {
        scene = new Scene(fxmlLoader("Login"));
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }

    public static Parent fxmlLoader(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ContainerManagementSystem.class.getResource("/views/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
