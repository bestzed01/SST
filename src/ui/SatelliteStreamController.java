package ui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.awt.Desktop;
import java.net.URI;

public class SatelliteStreamController {

    @FXML private Button backButton;

    // ----------- OPEN IN SYSTEM BROWSER -----------
    private void openExternal(String url) {
        try {
            if (Desktop.isDesktopSupported() &&
                Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {

                Desktop.getDesktop().browse(new URI(url));

            } else {
                System.err.println("Desktop browse not supported.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ----------- STREAM BUTTONS -----------
    @FXML private void onStream1() {
        openExternal("https://satellitemap.space");
    }

    @FXML private void onStream2() {
        openExternal("https://www.n2yo.com/?s=25544");
    }

    @FXML private void onStream3() {
        openExternal("https://eyes.nasa.gov/apps/orrery/#/home");
    }

    // ----------- BACK BUTTON -----------
    @FXML private void onBack() {
        try {
            MainMenu.loadMainMenu(backButton.getScene());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
