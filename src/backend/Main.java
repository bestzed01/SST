package backend;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.web.HTMLEditor;
public class Main extends Application {

    public static void main(String[] args) {
        // Initialize database BEFORE launching UI
        Database.initialize();
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        // Register stage globally for scene switching
        ui.SceneManager.setStage(primaryStage);

        // Load MainMenu
        Parent root = FXMLLoader.load(getClass().getResource("/ui/MainMenu.fxml"));
        Scene scene = new Scene(root);

        primaryStage.setScene(scene);
        primaryStage.setTitle("SST - Saidumars Space Tool");
        primaryStage.setMaximized(true);

        primaryStage.show();
    }
}
