package controllers;

import services.FileService;
import util.DialogUtil;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.HTMLEditor;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.util.Duration;

public class EditorController {

    @FXML private TextField titleField;
    @FXML private HTMLEditor htmlEditor;
    @FXML private Label statusLabel;

    private Timeline autoSave;

    @FXML
    public void initialize() {
        // Start auto-save every 10 seconds
        autoSave = new Timeline(new KeyFrame(Duration.seconds(10), e -> saveEntry()));
        autoSave.setCycleCount(Timeline.INDEFINITE);
        autoSave.play();

        // Optional: clear status on typing
        titleField.textProperty().addListener((obs, oldVal, newVal) -> statusLabel.setText(""));
        htmlEditor.htmlTextProperty().addListener((obs, oldVal, newVal) -> statusLabel.setText(""));
    }

    @FXML
    public void saveEntry() {
        String title = titleField.getText().trim();
        if (title.isEmpty()) {
            statusLabel.setText("Title is required ✖");
            return;
        }

        try {
            FileService.saveEntry(title, htmlEditor.getHtmlText());
            statusLabel.setText("Saved ✔");
            // Optional: popup info
            // DialogUtil.showInfo("Saved", "Diary entry '" + title + "' saved successfully!");
        } catch (Exception e) {
            statusLabel.setText("Save failed ✖");
            DialogUtil.showException("Error Saving Entry", "Could not save entry.", e);
        }
    }

    /**
     * Stop auto-save when closing editor
     */
    public void stopAutoSave() {
        if (autoSave != null) autoSave.stop();
    }
}
