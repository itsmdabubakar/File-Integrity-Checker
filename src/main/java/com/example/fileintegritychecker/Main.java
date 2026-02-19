package com.example.fileintegritychecker;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;

public class Main extends Application {

    // UI Fields
    private TextField txtMD5, txtSHA1, txtSHA256;
    private TextField txtExpectedHash;
    private Label lblResult;

    @Override
    public void start(Stage primaryStage) {

        // 1. SELECT FILE SECTION
        Label lblTitle = new Label("File Integrity Checker");
        lblTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button btnChoose = new Button("📁 Select File to Check");
        btnChoose.setMaxWidth(Double.MAX_VALUE); // Fill width

        Label lblFilename = new Label("No file selected");
        lblFilename.setStyle("-fx-text-fill: blue;");

        // 2. HASH DISPLAY SECTION
        txtMD5 = createReadOnlyField("MD5");
        txtSHA1 = createReadOnlyField("SHA-1");
        txtSHA256 = createReadOnlyField("SHA-256");

        // 3. VERIFICATION SECTION
        Separator sep = new Separator();
        Label lblVerify = new Label("Verify Integrity (Paste Expected Hash):");
        txtExpectedHash = new TextField();
        txtExpectedHash.setPromptText("Paste hash from website here...");

        lblResult = new Label("Waiting for input...");
        lblResult.setStyle("-fx-font-weight: bold; -fx-padding: 10;");

        // --- EVENTS ---

        // A. When file is chosen
        btnChoose.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            File file = fileChooser.showOpenDialog(primaryStage);

            if (file != null) {
                lblFilename.setText("Selected: " + file.getName());

                // Calculate Hashes
                txtMD5.setText(HashUtils.getFileHash(file, "MD5"));
                txtSHA1.setText(HashUtils.getFileHash(file, "SHA-1"));
                txtSHA256.setText(HashUtils.getFileHash(file, "SHA-256"));

                // Reset verification
                checkIntegrity();
            }
        });

        // B. When user types/pastes in the verification box
        txtExpectedHash.textProperty().addListener((observable, oldValue, newValue) -> {
            checkIntegrity();
        });

        // --- LAYOUT ---
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                lblTitle, btnChoose, lblFilename,
                new Label("MD5:"), txtMD5,
                new Label("SHA-1:"), txtSHA1,
                new Label("SHA-256:"), txtSHA256,
                sep,
                lblVerify, txtExpectedHash, lblResult
        );

        Scene scene = new Scene(layout, 400, 600);
        primaryStage.setTitle("JavaFX Hash Tool");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Helper to create the text fields
    private TextField createReadOnlyField(String prompt) {
        TextField txt = new TextField();
        txt.setEditable(false); // User cannot change the calculated hash
        txt.setStyle("-fx-background-color: #f4f4f4;");
        return txt;
    }

    // LOGIC: Compare the pasted text with the calculated hashes
    private void checkIntegrity() {
        String expected = txtExpectedHash.getText().trim().toLowerCase();

        if (expected.isEmpty()) {
            lblResult.setText("Waiting...");
            lblResult.setStyle("-fx-text-fill: black;");
            return;
        }

        // Check if the pasted text matches ANY of our calculated hashes
        boolean matchMD5 = txtMD5.getText().equals(expected);
        boolean matchSHA1 = txtSHA1.getText().equals(expected);
        boolean matchSHA256 = txtSHA256.getText().equals(expected);

        if (matchMD5 || matchSHA1 || matchSHA256) {
            lblResult.setText("✅ MATCH! File is Authentic.");
            lblResult.setStyle("-fx-background-color: #ccffcc; -fx-text-fill: green; -fx-padding: 10;");
        } else {
            lblResult.setText("❌ MISMATCH! File might be corrupted or tampered.");
            lblResult.setStyle("-fx-background-color: #ffcccc; -fx-text-fill: red; -fx-padding: 10;");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}