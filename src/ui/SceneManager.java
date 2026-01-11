package ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static Stage stage;

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void switchTo(String fxml) throws Exception {
        Parent root = FXMLLoader.load(SceneManager.class.getResource(fxml));
        stage.setScene(new Scene(root));
        stage.show();
    }
}
