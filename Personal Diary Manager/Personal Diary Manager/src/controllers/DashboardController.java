package controllers;

import util.ThemeManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.Scene;

public class DashboardController {

    @FXML private StackPane contentPane;

    @FXML private Button btnWrite;
    @FXML private Button btnBrowse;
    @FXML private Button btnSearch;
    @FXML private Button btnTheme;

    @FXML
    public void initialize() throws Exception {

        // load default view
        loadView("/editor.fxml");

        // button actions
        btnWrite.setOnAction(e -> {
            try { loadView("/editor.fxml"); }
            catch (Exception ex) { ex.printStackTrace(); }
        });

        btnBrowse.setOnAction(e -> {
            try { loadView("/browser.fxml"); }
            catch (Exception ex) { ex.printStackTrace(); }
        });

        btnSearch.setOnAction(e -> {
            try { loadView("/search.fxml"); }
            catch (Exception ex) { ex.printStackTrace(); }
        });

        btnTheme.setOnAction(e -> {
            Scene scene = btnTheme.getScene();
            if (scene != null) {
                ThemeManager.toggle(scene);
            }
        });
    }

    /**
     * Utility method to load a new FXML into contentPane
     */
    private void loadView(String fxmlPath) throws Exception {
        Node node = FXMLLoader.load(getClass().getResource(fxmlPath));
        contentPane.getChildren().setAll(node);
    }
}
