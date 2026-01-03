package controllers;

import services.DiaryService;
import models.DiaryEntry;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class SearchController {

    @FXML private TextField searchField;
    @FXML private ListView<DiaryEntry> results;

    private ObservableList<DiaryEntry> entries;
    private FilteredList<DiaryEntry> filtered;

    @FXML
    public void initialize() {
        // Load all diary entries
        entries = FXCollections.observableArrayList(DiaryService.loadAll());

        // Filtered list for live search
        filtered = new FilteredList<>(entries, e -> true);
        results.setItems(filtered);

        // Live search filtering
        searchField.textProperty().addListener((obs, old, val) -> {
            String text = val == null ? "" : val.toLowerCase();
            filtered.setPredicate(entry -> 
                entry.getTitle().toLowerCase().contains(text) ||
                entry.getContent().toLowerCase().contains(text)
            );
        });

        // Optional: double-click to open entry
        results.setOnMouseClicked(this::handleDoubleClick);
    }

    private void handleDoubleClick(MouseEvent event) {
        if (event.getClickCount() == 2) {
            DiaryEntry selected = results.getSelectionModel().getSelectedItem();
            if (selected != null) {
                openEntry(selected);
            }
        }
    }

    private void openEntry(DiaryEntry entry) {
        // TODO: Replace with actual opening logic (e.g., load in Editor)
        System.out.println("Opening entry: " + entry.getTitle());
    }
}
