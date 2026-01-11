package ui;

import java.io.IOException;

import backend.AppNavigation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import ui.SceneManager;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;


public class MainMenu {

    @FXML private MediaView backgroundVideo;

    @FXML private Button aibutton;
    @FXML private Button openStreamsButton;
    @FXML private Button calculator;
    @FXML private Button exitButton;

    @FXML
    private void initialize() {
        setupVideoBackground();
    }

    // AI Button
    @FXML
    private void onAI() throws Exception {
        SceneManager.switchTo("AI.fxml");
    }

    // Streams Button
   @FXML
private void onOpenStreams() {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SatelliteStream.fxml"));
        Parent root = loader.load();

        // Load into SAME window instead of opening a new Stage
        Stage stage = (Stage) openStreamsButton.getScene().getWindow();
        stage.setScene(new Scene(root, 1200, 800));
        stage.show();

    } catch (Exception e) {
        e.printStackTrace();
    }
}



    // Calculator Button
    @FXML
    private void onCalculator() {
        
        AppNavigation.OpenCalculatorWindow();
    }

    // Exit
    @FXML
    private void onExit() {
        exitButton.getScene().getWindow().hide();
    }
    
@FXML
public void onMissionLogs(ActionEvent event) {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/MissionLogs.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    
    
    //weather
@FXML
private void onWeather(ActionEvent event) throws IOException {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("Weather.fxml"));
    Scene weatherScene = new Scene(loader.load(), 900, 600);

    // Get the current stage from the event
    Stage stage = (Stage)((javafx.scene.Node)event.getSource()).getScene().getWindow();

    // Pass stage to WeatherController
    WeatherController controller = loader.getController();
    controller.setMainStage(stage);

    // Switch scene
    stage.setScene(weatherScene);
}



    private void setupVideoBackground() {
        String path = getClass().getResource("vidik.mp4").toExternalForm();
        Media media = new Media(path);
        MediaPlayer player = new MediaPlayer(media);
        backgroundVideo.setMediaPlayer(player);
        player.setCycleCount(MediaPlayer.INDEFINITE);
        player.setMute(true);
        player.play();

    }
   public static void loadMainMenu(Scene scene) {
    try {
        FXMLLoader loader = new FXMLLoader(MainMenu.class.getResource("MainMenu.fxml"));
        Parent root = loader.load();
        scene.setRoot(root);
    } catch (Exception e) {
        e.printStackTrace();
    }
}


}
