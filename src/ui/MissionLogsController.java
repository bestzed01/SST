package ui;

import backend.Database;
import backend.MissionLog;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Button;

public class MissionLogsController {

    @FXML private TableView<MissionLog> logsTable;
    @FXML private TableColumn<MissionLog, Integer> colId;
    @FXML private TableColumn<MissionLog, String> colTitle;
    @FXML private TableColumn<MissionLog, String> colDate;
    @FXML private TableColumn<MissionLog, String> colDetails;

    @FXML private TextField titleField;
    @FXML private TextField dateField;
    @FXML private TextArea detailsField;
    @FXML private Button backButton;


    
    // Called automatically when FXML loads
    @FXML
    public void initialize() {
        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        colTitle.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));
        colDate.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDate()));
        colDetails.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDetails()));

        loadTable();
    }

    @FXML
    private void loadTable() {
        logsTable.setItems(FXCollections.observableArrayList(Database.getMissions()));
    }

    @FXML
    private void onAdd() {
        Database.insertMission(titleField.getText(), dateField.getText(), detailsField.getText());
        loadTable();
        titleField.clear();
        dateField.clear();
        detailsField.clear();
    }

    @FXML
    private void onBack() {
        try {
            MainMenu.loadMainMenu(backButton.getScene());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    }

