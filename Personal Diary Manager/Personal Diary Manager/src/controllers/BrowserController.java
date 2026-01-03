package controllers;

import models.DiaryEntry;
import services.DiaryService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class BrowserController {

    @FXML private ListView<DiaryEntry> listView;
    @FXML private TextField searchField;

    private ObservableList<DiaryEntry> entries;
    private FilteredList<DiaryEntry> filtered;

    @FXML
    public void initialize() {

        // load data
        entries = FXCollections.observableArrayList(DiaryService.loadAll());

        // prepare filter list
        filtered = new FilteredList<>(entries, d -> true);

        listView.setItems(filtered);

        // live search
        searchField.textProperty().addListener((obs, old, val) -> {
            String text = val == null ? "" : val.toLowerCase();

            filtered.setPredicate(entry -> 
                entry.getTitle().toLowerCase().contains(text) ||
                entry.getContent().toLowerCase().contains(text)
            );
        });

        // optional: ensure item rendering
        listView.setCellFactory(list -> new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(DiaryEntry item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) setText(null);
                else setText(item.getTitle() + "  —  " + item.getDate());
            }
        });

        // double-click open entry
        listView.setOnMouseClicked(this::onItemDoubleClick);
    }

    // called from Refresh button in FXML
    @FXML
    private void refresh() {
        entries.setAll(DiaryService.loadAll());
    }

    private void onItemDoubleClick(MouseEvent event) {
        if (event.getClickCount() == 2) {
            DiaryEntry selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                openEntry(selected);
            }
        }
    }

    private void openEntry(DiaryEntry entry) {
        // TODO: replace with your navigation logic
        System.out.println("Opening: " + entry.getTitle());
    }
}
