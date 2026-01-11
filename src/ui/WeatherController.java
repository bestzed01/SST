package ui;

import javafx.animation.*;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.Sphere;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.Parent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class WeatherController {

    private Stage mainStage;
    private final Random random = new Random();

    // FXML elements
    @FXML private Button backButton;
    @FXML private VBox nasaDataPanel;
    @FXML private StackPane visualizationContainer;

    // 3D scene elements
    private PerspectiveCamera camera;
    private Group root3D;
    private Group cubeMatrix;
    private double cameraDistance = -9000; // Outside view

    // Space weather label
    private Label kpLabel;

    // Scheduled executor for periodic KP updates
    private ScheduledExecutorService scheduler;

    public void setMainStage(Stage stage) {
        this.mainStage = stage;
    }

    @FXML
    private void initialize() {
        // --- 1. 3D Cube Setup ---
        root3D = new Group();
        cubeMatrix = new Group();
        setupCubeMatrix(10, 250); // 10x10x10 cubes, spaced 250 units
        root3D.getChildren().add(cubeMatrix);

        camera = new PerspectiveCamera(true);
        camera.setNearClip(0.1);
        camera.setFarClip(20000.0);
        camera.setTranslateZ(cameraDistance);

        SubScene subScene = new SubScene(root3D, 400, 400, true, SceneAntialiasing.BALANCED);
        subScene.setCamera(camera);
        subScene.setFill(Color.BLACK);
        subScene.widthProperty().bind(visualizationContainer.widthProperty().multiply(0.9));
        subScene.heightProperty().bind(visualizationContainer.heightProperty().multiply(0.9));
        visualizationContainer.getChildren().add(subScene);

        setupMouseControl(subScene);
        startSpaceSimulation();

        // --- 2. NASA / KP Data Panel ---
        kpLabel = new Label("Fetching KP index...");
        kpLabel.setStyle("-fx-text-fill: #00faff; -fx-font-size: 20; -fx-font-weight: bold;");
        nasaDataPanel.getChildren().clear();
        nasaDataPanel.getChildren().add(kpLabel);
        nasaDataPanel.setStyle("-fx-background-color: #111418; -fx-padding: 10; -fx-border-color: #00faff; -fx-border-width: 2;");

        // --- 3. Scheduler for live KP updates ---
        scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(this::updateKP, 0, 5, TimeUnit.MINUTES);

        // --- 4. Back button handler ---
        backButton.setOnAction(e -> goBack());
    }

    // --- Cube matrix creation ---
    private void setupCubeMatrix(int count, double spacing) {
        double halfCount = count / 2.0;
        double size = 20;

        for (int x = 0; x < count; x++) {
            for (int y = 0; y < count; y++) {
                for (int z = 0; z < count; z++) {
                    Box marker = new Box(size, size, size);
                    marker.setMaterial(new PhongMaterial(Color.LIGHTSKYBLUE));
                    marker.setTranslateX((x - halfCount) * spacing);
                    marker.setTranslateY((y - halfCount) * spacing);
                    marker.setTranslateZ((z - halfCount) * spacing);
                    cubeMatrix.getChildren().add(marker);
                }
            }
        }
    }

    // --- Mouse zoom and rotation ---
    private void setupMouseControl(SubScene scene) {
        // Zoom
        scene.setOnScroll(event -> {
            double zoomFactor = 1.05;
            cameraDistance *= (event.getDeltaY() < 0) ? zoomFactor : 1 / zoomFactor;
            cameraDistance = Math.max(-15000, Math.min(-500, cameraDistance));
            camera.setTranslateZ(cameraDistance);
        });

        // Rotation
        Rotate xRotate = new Rotate(0, Rotate.X_AXIS);
        Rotate yRotate = new Rotate(0, Rotate.Y_AXIS);
        cubeMatrix.getTransforms().addAll(xRotate, yRotate);

        final double[] anchorX = new double[1];
        final double[] anchorY = new double[1];
        final double[] anchorAngleX = new double[1];
        final double[] anchorAngleY = new double[1];

        scene.setOnMousePressed(event -> {
            anchorX[0] = event.getSceneX();
            anchorY[0] = event.getSceneY();
            anchorAngleX[0] = xRotate.getAngle();
            anchorAngleY[0] = yRotate.getAngle();
        });

        scene.setOnMouseDragged(event -> {
            double angleX = anchorAngleX[0] - (anchorY[0] - event.getSceneY());
            double angleY = anchorAngleY[0] + (anchorX[0] - event.getSceneX());
            xRotate.setAngle(angleX);
            yRotate.setAngle(angleY);
        });
    }

    // --- Space dust & asteroid simulation ---
    private void startSpaceSimulation() {
        Timeline rotationTimeline = new Timeline(new KeyFrame(Duration.seconds(0.02), e -> {
            cubeMatrix.setRotationAxis(Rotate.Y_AXIS);
            cubeMatrix.setRotate(cubeMatrix.getRotate() + 0.05);
        }));
        rotationTimeline.setCycleCount(Timeline.INDEFINITE);
        rotationTimeline.play();

        Timeline dustTimeline = new Timeline(new KeyFrame(Duration.seconds(0.2), e -> {
            if (root3D.getChildren().size() < 1500) {
                Sphere particle = new Sphere(1);
                particle.setMaterial(new PhongMaterial(Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble())));
                particle.setTranslateX(random.nextDouble() * 1000 + 500);
                particle.setTranslateY(random.nextDouble() * 1000 - 500);
                particle.setTranslateZ(random.nextDouble() * 1000 - 500);
                root3D.getChildren().add(particle);
            }
        }));
        dustTimeline.setCycleCount(Timeline.INDEFINITE);
        dustTimeline.play();

        Timeline asteroidTimeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
            if (root3D.getChildren().size() < 2000) {
                Box asteroid = new Box(random.nextDouble() * 20 + 10, random.nextDouble() * 20 + 10, random.nextDouble() * 20 + 10);
                asteroid.setMaterial(new PhongMaterial(Color.DARKGRAY));
                asteroid.setTranslateX(random.nextDouble() * 2000 + 1000);
                asteroid.setTranslateY(random.nextDouble() * 2000 - 1000);
                asteroid.setTranslateZ(random.nextDouble() * 2000 - 1000);
                root3D.getChildren().add(asteroid);

                Translate translate = new Translate(0, 0, 0);
                asteroid.getTransforms().add(translate);

                AnimationTimer timer = new AnimationTimer() {
                    private final double speed = 5.0;
                    private long lastUpdate = 0;
                    @Override
                    public void handle(long now) {
                        if (lastUpdate > 0) {
                            double elapsed = (now - lastUpdate) / 1_000_000_000.0;
                            translate.setX(translate.getX() - speed * elapsed * 50);
                            if (asteroid.getTranslateX() + translate.getX() < -2000) {
                                root3D.getChildren().remove(asteroid);
                                stop();
                            }
                        }
                        lastUpdate = now;
                    }
                };
                timer.start();
            }
        }));
        asteroidTimeline.setCycleCount(Timeline.INDEFINITE);
        asteroidTimeline.play();
    }

    // --- Fetch KP and update panel ---
    private void updateKP() {
        double kpValue = SpaceWeatherService.fetchKP();
        String aurora = getAuroraStatus(kpValue);

        Platform.runLater(() -> {
            kpLabel.setText(String.format("KP Index: %.2f\nAurora: %s", kpValue, aurora));
            kpLabel.setTextFill(getAuroraColor(kpValue));
        });
    }

    // --- Aurora status text based on KP ---
    private String getAuroraStatus(double kp) {
        if (kp < 3) return "Quiet";
        if (kp < 5) return "Minor";
        if (kp < 7) return "Moderate";
        return "Strong";
    }

    // --- Aurora label color ---
    private Color getAuroraColor(double kp) {
        if (kp < 3) return Color.LIGHTBLUE;
        if (kp < 5) return Color.LIGHTGREEN;
        if (kp < 7) return Color.GOLD;
        return Color.RED;
    }

    // --- Back button action ---
    private void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("MainMenu.fxml"));
            Parent root = loader.load();
            mainStage.setScene(new Scene(root, 900, 600));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
