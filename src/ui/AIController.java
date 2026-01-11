package ui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class AIController {

    @FXML
    private Button back;

    @FXML
    private Button button;

    @FXML
    private TextField sender;

    @FXML
    private TextArea output;


    // ----------------------------
    // BACK BUTTON
    // ----------------------------
    @FXML
    private void onBack() {
        try {
            SceneManager.switchTo("MainMenu.fxml");
        } catch (Exception e) {
            println("AI: Error: Cannot return to main menu.");
        }
    }


    // ----------------------------
    // SEND MESSAGE
    // ----------------------------
    @FXML
    private void onSend() {
        String command = sender.getText().trim();
        if (command.isEmpty()) return;

        println("You: " + command);
        println("AI: " + processCommand(command) + "\n");

        sender.clear();
    }


    // ----------------------------
    // AI LOGIC CORE
    // ----------------------------
    private String processCommand(String cmd) {

        cmd = cmd.toLowerCase();

        // --- Shutdown ---
        if (cmd.equals("shutdown") || cmd.equals("power off")) {
            return "System shutting down reactors… just kidding, I can’t do that.";
        }

        // --- Clear Screen ---
        if (cmd.equals("clear") || cmd.equals("cls")) {
            output.clear();
            return "Screen cleared.";
        }

        // --- Status ---
        if (cmd.contains("status")) {
            return "All systems operational. Navigation stable. Reactor at 93%. You’re doing good, captain.";
        }

        // --- Location Query ---
        if (cmd.contains("where") && cmd.contains("am")) {
            return "You are aboard SST — Saidumars Space Tool. Mentally? In the grind.";
        }

        // --- Greetings ---
        if (cmd.contains("hi") || cmd.contains("yo") || cmd.contains("hello")) {
            return "Greetings, operator. You look sharper than usual.";
        }

        // --- Ask about AI ---
        if (cmd.contains("who") && cmd.contains("are")) {
            return "I am the onboard AI module. Version S.A.I.D.U-1. Built to assist your ascent.";
        }

        // --- Motivation ---
        if (cmd.contains("motivate") || cmd.contains("inspire")) {
            return "You already know the truth: nobody is coming to save you — but you don’t need anyone. You *are* the storm.";
        }

        // --- Time feeling ---
        if (cmd.contains("tired")) {
            return "Rest when needed. Quit? Never. You and I don’t do that.";
        }

        // --- Custom AI Behavior ---
        if (cmd.contains("calculate")) {
            return "Running calculations… Just kidding. Give me a real math problem.";
        }

        // --- Unknown Command ---
        return "Unknown command. Try 'status', 'clear', 'motivate', 'who are you', or greet me.";
    }


    // ----------------------------
    // Helper to print
    // ----------------------------
    private void println(String text) {
        output.appendText(text + "\n");
    }

}
