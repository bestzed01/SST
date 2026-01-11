package ui;

import java.io.File;

import backend.Exoplanet;
import backend.ExoplanetData;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.text.Text;

public class MissionPlannerController {

    // LEFT PANEL
    @FXML private TextField currentLocationField;
    @FXML private TextField destinationField;
    @FXML private Button ApplyButton;
    @FXML private Button ResetButton;
    @FXML private ListView<Exoplanet> planetListView;
    @FXML private Text currentLocationLabel;
    @FXML private Text destinationLabel;
    @FXML private Text availableLabel;

    // RIGHT PANEL
    @FXML private MediaView planetMedia;
    @FXML private Text estimatedDistanceText;
    @FXML private Text etaText;
    @FXML private Text fuelRequirementText;

    @FXML
    private void initialize() {
        // --- MEDIA ---
        try {
            String path = new File("src/ui/sss.mp4").toURI().toString();
            Media media = new Media(path);
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            planetMedia.setMediaPlayer(mediaPlayer);
            mediaPlayer.setAutoPlay(true);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- PLANET LIST ---
        planetListView.getItems().addAll(ExoplanetData.getPlanets());

        // --- BUTTONS ---
        ApplyButton.setOnAction(e -> calculateDistance());
        ResetButton.setOnAction(e -> resetFields());
    }

    private void calculateDistance() {
        Exoplanet selected = planetListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            estimatedDistanceText.setText("Estimated distance: Select a planet!");
            etaText.setText("Estimated ETA: N/A");
            fuelRequirementText.setText("Fuel requirement: N/A");
            return;
        }

        String from = currentLocationField.getText().trim();
        String to = destinationField.getText().trim();
        if (from.isEmpty() || to.isEmpty()) {
            estimatedDistanceText.setText("Estimated distance: INVALID INPUT");
            etaText.setText("Estimated ETA: N/A");
            fuelRequirementText.setText("Fuel requirement: N/A");
            return;
        }

        double distance = selected.getDistance(); // in light-years
        double speed = 0.1; // fraction of light speed
        double etaYears = distance / speed;
        double fuel = distance * 0.5; // dummy fuel formula

        estimatedDistanceText.setText(String.format("Estimated distance: %.2f ly", distance));
        etaText.setText(String.format("Estimated ETA: %.1f years", etaYears));
        fuelRequirementText.setText(String.format("Fuel requirement: %.2f units", fuel));
    }

    private void resetFields() {
        currentLocationField.setText("Earth");
        destinationField.clear();
        planetListView.getSelectionModel().clearSelection();
        estimatedDistanceText.setText("Estimated distance:");
        etaText.setText("Estimated ETA:");
        fuelRequirementText.setText("Fuel requirement:");
    }
}
