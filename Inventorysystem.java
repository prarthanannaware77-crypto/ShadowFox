package com.prarthana;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Inventorysystem extends Application {

    private TableView<Item> table;
    private ObservableList<Item> inventoryList;

    private TextField idField, nameField, quantityField;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        inventoryList = FXCollections.observableArrayList();

        // Title Label
        Label title = new Label("Inventory Management System");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: white;");

        // Input Fields
        idField = createTextField("Enter Item ID");
        nameField = createTextField("Enter Item Name");
        quantityField = createTextField("Enter Quantity");

        // Buttons
        Button addButton = createButton("➕ Add Item", "#4CAF50");
        Button updateButton = createButton("✏ Update Item", "#2196F3");
        Button deleteButton = createButton("🗑 Delete Item", "#F44336");

        addButton.setOnAction(e -> addItem());
        updateButton.setOnAction(e -> updateItem());
        deleteButton.setOnAction(e -> deleteItem());

        // Form Layout
        GridPane form = new GridPane();
        form.setPadding(new Insets(20));
        form.setHgap(15);
        form.setVgap(15);
        form.add(new Label("Item ID:"), 0, 0);
        form.add(idField, 1, 0);
        form.add(new Label("Item Name:"), 0, 1);
        form.add(nameField, 1, 1);
        form.add(new Label("Quantity:"), 0, 2);
        form.add(quantityField, 1, 2);

        HBox buttonBox = new HBox(15, addButton, updateButton, deleteButton);
        buttonBox.setAlignment(Pos.CENTER);

        // Table
        table = new TableView<>();
        table.setItems(inventoryList);
        table.setStyle("-fx-background-color: white; -fx-font-size: 14px;");

        TableColumn<Item, String> idColumn = new TableColumn<>("Item ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.setPrefWidth(150);

        TableColumn<Item, String> nameColumn = new TableColumn<>("Item Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setPrefWidth(200);

        TableColumn<Item, Integer> quantityColumn = new TableColumn<>("Quantity");
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        quantityColumn.setPrefWidth(100);

        table.getColumns().addAll(idColumn, nameColumn, quantityColumn);

        VBox layout = new VBox(20, title, form, buttonBox, table);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: linear-gradient(to right, #7b2ff7, #f107a3);");

        Scene scene = new Scene(layout, 700, 600);
        stage.setScene(scene);
        stage.setTitle("Inventory Management System");
        stage.show();
    }

    private TextField createTextField(String placeholder) {
        TextField tf = new TextField();
        tf.setPromptText(placeholder);
        tf.setStyle("-fx-background-radius: 8px; -fx-padding: 8px;");
        return tf;
    }

    private Button createButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; "
                + "-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 8px; "
                + "-fx-pref-width: 130px; -fx-pref-height: 40px;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + color + ", 20%); "
                + "-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; "
                + "-fx-background-radius: 8px; -fx-pref-width: 130px; -fx-pref-height: 40px;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; "
                + "-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 8px; "
                + "-fx-pref-width: 130px; -fx-pref-height: 40px;"));
        return btn;
    }

    private void addItem() {
        String id = idField.getText();
        String name = nameField.getText();
        int quantity;
        try {
            quantity = Integer.parseInt(quantityField.getText());
        } catch (NumberFormatException e) {
            showAlert("Quantity must be a number.");
            return;
        }

        if (id.isEmpty() || name.isEmpty()) {
            showAlert("Please enter all fields.");
            return;
        }

        inventoryList.add(new Item(id, name, quantity));
        clearFields();
    }

    private void updateItem() {
        Item selectedItem = table.getSelectionModel().getSelectedItem();
        if (selectedItem == null) {
            showAlert("Please select an item to update.");
            return;
        }

        String id = idField.getText();
        String name = nameField.getText();
        int quantity;
        try {
            quantity = Integer.parseInt(quantityField.getText());
        } catch (NumberFormatException e) {
            showAlert("Quantity must be a number.");
            return;
        }

        selectedItem.setId(id);
        selectedItem.setName(name);
        selectedItem.setQuantity(quantity);
        table.refresh();
        clearFields();
    }

    private void deleteItem() {
        Item selectedItem = table.getSelectionModel().getSelectedItem();
        if (selectedItem == null) {
            showAlert("Please select an item to delete.");
            return;
        }
        inventoryList.remove(selectedItem);
        clearFields();
    }

    private void clearFields() {
        idField.clear();
        nameField.clear();
        quantityField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class Item {
        private String id;
        private String name;
        private int quantity;

        public Item(String id, String name, int quantity) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}
