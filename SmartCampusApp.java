package com.smartcampus;

import com.smartcampus.data.CampusData;
import com.smartcampus.model.FoundItem;
import com.smartcampus.model.Item;
import com.smartcampus.model.LostItem;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SmartCampusApp extends Application {

    private final ObservableList<Item> masterData =
            FXCollections.observableArrayList();

    private FilteredList<Item> filteredData;
    private TableView<Item> table;

    private TextField nameField;
    private TextField colorField;
    private TextField locationField;
    private TextField descriptionField;
    private TextField personField;
    private TextField searchField;

    private ComboBox<String> categoryBox;
    private ComboBox<String> typeBox;
    private ComboBox<String> filterBox;
    private DatePicker datePicker;

    private Label totalLabel;
    private Label lostLabel;
    private Label foundLabel;
    private Label returnedLabel;

    @Override
    public void start(Stage stage) {
        masterData.addAll(CampusData.load());
        filteredData = new FilteredList<>(masterData, item -> true);

        Label title = new Label("SMART CAMPUS");
        title.setStyle("-fx-font-size: 27px; -fx-font-weight: bold; "
                + "-fx-text-fill: #17365D;");

        Label subtitle = new Label("LOST & FOUND MANAGEMENT SYSTEM");
        subtitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #526174;");

        VBox heading = new VBox(5, title, subtitle);
        heading.setAlignment(Pos.CENTER);
        heading.setPadding(new Insets(18));

        VBox dashboard = createDashboard();
        VBox form = createForm();
        HBox searchBar = createSearchBar();
        table = createTable();
        HBox actionBar = createActionBar();

        VBox content = new VBox(14, dashboard, form,
                searchBar, table, actionBar);
        content.setPadding(new Insets(15));
        VBox.setVgrow(table, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setTop(heading);
        root.setCenter(content);
        root.setStyle("-fx-background-color: #F3F6FA;");

        Scene scene = new Scene(root, 1150, 780);
        stage.setTitle("Smart Campus Lost & Found Management System");
        stage.setScene(scene);
        stage.setMinWidth(950);
        stage.setMinHeight(680);

        updateDashboard();
        stage.show();
    }

    private VBox createDashboard() {
        totalLabel = new Label("0");
        lostLabel = new Label("0");
        foundLabel = new Label("0");
        returnedLabel = new Label("0");

        HBox cards = new HBox(12,
                createCard("Total Reports", totalLabel),
                createCard("Lost Items", lostLabel),
                createCard("Found Items", foundLabel),
                createCard("Returned", returnedLabel));
        cards.setAlignment(Pos.CENTER);
        return new VBox(cards);
    }

    private VBox createCard(String heading, Label value) {
        Label title = new Label(heading);
        title.setStyle("-fx-font-size: 13px; -fx-text-fill: #526174;");
        value.setStyle("-fx-font-size: 25px; -fx-font-weight: bold; "
                + "-fx-text-fill: #17365D;");

        VBox card = new VBox(7, title, value);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(13));
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle("-fx-background-color: white; "
                + "-fx-background-radius: 9; "
                + "-fx-border-color: #DCE3EC; "
                + "-fx-border-radius: 9;");
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    private VBox createForm() {
        Label heading = new Label("REPORT AN ITEM");
        heading.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; "
                + "-fx-text-fill: #17365D;");

        typeBox = new ComboBox<>(
                FXCollections.observableArrayList("LOST", "FOUND"));
        typeBox.setValue("LOST");
        typeBox.setMaxWidth(Double.MAX_VALUE);

        nameField = new TextField();
        nameField.setPromptText("e.g. Student ID Card");

        colorField = new TextField();
        colorField.setPromptText("e.g. Blue");

        categoryBox = new ComboBox<>(FXCollections.observableArrayList(
                "ID Card", "Book", "Bag", "Bottle",
                "Electronics", "Clothing", "Other"));
        categoryBox.setPromptText("Select category");
        categoryBox.setMaxWidth(Double.MAX_VALUE);

        locationField = new TextField();
        locationField.setPromptText("e.g. Library");

        datePicker = new DatePicker(LocalDate.now());
        datePicker.setMaxWidth(Double.MAX_VALUE);

        descriptionField = new TextField();
        descriptionField.setPromptText("Additional details (optional)");

        personField = new TextField();
        personField.setPromptText("Reporter / Finder name");

        Button submitButton = new Button("Submit Report");
        submitButton.setDefaultButton(true);
        submitButton.setStyle("-fx-background-color: #2563EB; "
                + "-fx-text-fill: white; -fx-font-weight: bold;");
        submitButton.setOnAction(event -> addItem());

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(12));

        ColumnConstraints c1 = new ColumnConstraints();
        ColumnConstraints c2 = new ColumnConstraints();
        ColumnConstraints c3 = new ColumnConstraints();
        ColumnConstraints c4 = new ColumnConstraints();
        c1.setPercentWidth(15);
        c2.setPercentWidth(35);
        c3.setPercentWidth(15);
        c4.setPercentWidth(35);
        grid.getColumnConstraints().addAll(c1, c2, c3, c4);

        grid.add(new Label("Report Type:"), 0, 0);
        grid.add(typeBox, 1, 0);
        grid.add(new Label("Item Name:"), 2, 0);
        grid.add(nameField, 3, 0);

        grid.add(new Label("Colour:"), 0, 1);
        grid.add(colorField, 1, 1);
        grid.add(new Label("Category:"), 2, 1);
        grid.add(categoryBox, 3, 1);

        grid.add(new Label("Location:"), 0, 2);
        grid.add(locationField, 1, 2);
        grid.add(new Label("Date:"), 2, 2);
        grid.add(datePicker, 3, 2);

        grid.add(new Label("Description:"), 0, 3);
        grid.add(descriptionField, 1, 3);
        grid.add(new Label("Your Name:"), 2, 3);
        grid.add(personField, 3, 3);
        grid.add(submitButton, 3, 4);

        VBox box = new VBox(8, heading, grid);
        box.setPadding(new Insets(13));
        box.setStyle("-fx-background-color: white; "
                + "-fx-background-radius: 9; "
                + "-fx-border-color: #DCE3EC; "
                + "-fx-border-radius: 9;");
        return box;
    }

    private HBox createSearchBar() {
        searchField = new TextField();
        searchField.setPromptText(
                "Search by ID, name, colour, category, location or description...");
        HBox.setHgrow(searchField, Priority.ALWAYS);

        filterBox = new ComboBox<>(FXCollections.observableArrayList(
                "ALL", "LOST", "FOUND", "RETURNED"));
        filterBox.setValue("ALL");
        filterBox.setPrefWidth(150);

        searchField.textProperty().addListener(
                (observable, oldValue, newValue) -> applyFilters());
        filterBox.setOnAction(event -> applyFilters());

        HBox bar = new HBox(10, searchField,
                new Label("Filter:"), filterBox);
        bar.setAlignment(Pos.CENTER_LEFT);
        return bar;
    }

    private TableView<Item> createTable() {
        TableView<Item> view = new TableView<>(filteredData);
        view.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        view.setPlaceholder(new Label("No reports to display."));

        TableColumn<Item, String> idColumn = new TableColumn<>("Report ID");
        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        TableColumn<Item, String> typeColumn = new TableColumn<>("Type");
        typeColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getType()));

        TableColumn<Item, String> nameColumn = new TableColumn<>("Item Name");
        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        TableColumn<Item, String> colorColumn = new TableColumn<>("Colour");
        colorColumn.setCellValueFactory(
                new PropertyValueFactory<>("color"));

        TableColumn<Item, String> categoryColumn =
                new TableColumn<>("Category");
        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        TableColumn<Item, String> locationColumn =
                new TableColumn<>("Location");
        locationColumn.setCellValueFactory(
                new PropertyValueFactory<>("location"));

        TableColumn<Item, LocalDate> dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("date"));

        TableColumn<Item, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        view.getColumns().addAll(idColumn, typeColumn, nameColumn,
                colorColumn, categoryColumn, locationColumn,
                dateColumn, statusColumn);

        return view;
    }

    private HBox createActionBar() {
        Button matchButton = new Button("Find Matches");
        Button returnedButton = new Button("Mark as Returned");
        Button deleteButton = new Button("Delete Report");
        Button refreshButton = new Button("Refresh");

        matchButton.setOnAction(event -> showMatches());
        returnedButton.setOnAction(event -> markReturned());
        deleteButton.setOnAction(event -> deleteItem());
        refreshButton.setOnAction(event -> {
            searchField.clear();
            filterBox.setValue("ALL");
            applyFilters();
            updateDashboard();
        });

        HBox bar = new HBox(10, matchButton, returnedButton,
                deleteButton, refreshButton);
        bar.setAlignment(Pos.CENTER);
        return bar;
    }

    private void addItem() {
        String name = nameField.getText().trim();
        String color = colorField.getText().trim();
        String location = locationField.getText().trim();
        String description = descriptionField.getText().trim();
        String person = personField.getText().trim();

        if (name.isEmpty() || color.isEmpty()
                || location.isEmpty() || person.isEmpty()
                || categoryBox.getValue() == null
                || datePicker.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Missing information",
                    "Please fill in all required fields.");
            return;
        }

        Item newItem;
        if ("LOST".equals(typeBox.getValue())) {
            newItem = new LostItem(name, color, categoryBox.getValue(),
                    location, datePicker.getValue(), description, person);
        } else {
            newItem = new FoundItem(name, color, categoryBox.getValue(),
                    location, datePicker.getValue(), description, person);
        }

        masterData.add(newItem);

        if (!saveData()) {
            masterData.remove(newItem);
            return;
        }

        updateDashboard();
        clearForm();

        showAlert(Alert.AlertType.INFORMATION, "Report submitted",
                "Your report was saved successfully.\nReport ID: "
                        + newItem.getId());
    }

    private void applyFilters() {
        String keyword = searchField.getText().trim().toLowerCase();
        String selectedType = filterBox.getValue();

        filteredData.setPredicate(item -> {
            String searchable = (item.getId() + " "
                    + item.getName() + " "
                    + item.getColor() + " "
                    + item.getCategory() + " "
                    + item.getLocation() + " "
                    + item.getDescription()).toLowerCase();

            boolean matchesKeyword = searchable.contains(keyword);
            boolean matchesType;

            if ("ALL".equals(selectedType)) {
                matchesType = true;
            } else if ("RETURNED".equals(selectedType)) {
                matchesType = "RETURNED".equals(item.getStatus());
            } else {
                matchesType = selectedType.equals(item.getType())
                        && "OPEN".equals(item.getStatus());
            }

            return matchesKeyword && matchesType;
        });
    }

    private void showMatches() {
        StringBuilder result = new StringBuilder();
        int count = 0;

        for (Item lost : masterData) {
            if (!(lost instanceof LostItem)
                    || !"OPEN".equals(lost.getStatus())) {
                continue;
            }

            for (Item found : masterData) {
                if (found instanceof FoundItem
                        && "OPEN".equals(found.getStatus())
                        && lost.matches(found)) {
                    count++;
                    result.append("Match ").append(count)
                            .append("\nLost Report ID: ")
                            .append(lost.getId())
                            .append("\nFound Report ID: ")
                            .append(found.getId())
                            .append("\nItem: ").append(lost.getName())
                            .append("\nColour: ").append(lost.getColor())
                            .append("\nCategory: ").append(lost.getCategory())
                            .append("\n\n");
                }
            }
        }

        if (count == 0) {
            result.append("No possible matches found.\n")
                    .append("A match requires the same item name, colour "
                            + "and category.");
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Possible Matches");
        alert.setHeaderText("Lost & Found Matching Results");
        alert.setContentText(result.toString());
        alert.getDialogPane().setMinWidth(420);
        alert.showAndWait();
    }

    private void markReturned() {
        Item selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "No report selected",
                    "Please select a report from the table.");
            return;
        }

        if ("RETURNED".equals(selected.getStatus())) {
            showAlert(Alert.AlertType.INFORMATION, "Already returned",
                    "This report is already marked as returned.");
            return;
        }

        selected.setStatus("RETURNED");

        if (!saveData()) {
            selected.setStatus("OPEN");
            return;
        }

        table.refresh();
        updateDashboard();
        applyFilters();

        showAlert(Alert.AlertType.INFORMATION, "Status updated",
                "The report has been marked as returned.");
    }

    private void deleteItem() {
        Item selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "No report selected",
                    "Please select a report to delete.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirm deletion");
        confirmation.setHeaderText("Delete report " + selected.getId() + "?");
        confirmation.setContentText(
                "This action cannot be undone. Do you want to continue?");

        if (confirmation.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {
            int index = masterData.indexOf(selected);
            masterData.remove(selected);

            if (!saveData()) {
                masterData.add(Math.max(0, index), selected);
                table.refresh();
                return;
            }

            updateDashboard();
            applyFilters();
        }
    }

    private void updateDashboard() {
        long lost = masterData.stream()
                .filter(item -> item instanceof LostItem).count();
        long found = masterData.stream()
                .filter(item -> item instanceof FoundItem).count();
        long returned = masterData.stream()
                .filter(item -> "RETURNED".equals(item.getStatus())).count();

        totalLabel.setText(String.valueOf(masterData.size()));
        lostLabel.setText(String.valueOf(lost));
        foundLabel.setText(String.valueOf(found));
        returnedLabel.setText(String.valueOf(returned));
    }

    private boolean saveData() {
        try {
            CampusData.save(new ArrayList<>(masterData));
            return true;
        } catch (IOException exception) {
            showAlert(Alert.AlertType.ERROR, "File save error",
                    "The report could not be saved.\n"
                            + exception.getMessage());
            return false;
        }
    }

    private void clearForm() {
        typeBox.setValue("LOST");
        nameField.clear();
        colorField.clear();
        categoryBox.setValue(null);
        locationField.clear();
        datePicker.setValue(LocalDate.now());
        descriptionField.clear();
        personField.clear();
    }

    private void showAlert(Alert.AlertType type, String title,
                           String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @Override
    public void stop() {
        try {
            CampusData.save(new ArrayList<>(masterData));
        } catch (IOException exception) {
            System.err.println("Could not save data on exit: "
                    + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
