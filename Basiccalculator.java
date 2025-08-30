package com.prarthana;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Basiccalculator extends Application {

    private TextField numField1, numField2;
    private Label resultLabel;

    @Override
    public void start(Stage stage) {
        // Title
        Label title = new Label("✨ Stylish JavaFX Calculator ✨");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        // Input fields
        numField1 = new TextField();
        numField2 = new TextField();
        numField1.setPromptText("Enter first number");
        numField2.setPromptText("Enter second number");

        numField1.setStyle("-fx-background-color: #ffffff; -fx-border-radius: 8px; -fx-background-radius: 8px;");
        numField2.setStyle("-fx-background-color: #ffffff; -fx-border-radius: 8px; -fx-background-radius: 8px;");

        // Result
        resultLabel = new Label("Result: ");
        resultLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #f4f4f4;");

        // Buttons for basic operations
        Button addBtn = createButton("+");
        Button subBtn = createButton("-");
        Button mulBtn = createButton("×");
        Button divBtn = createButton("÷");

        HBox basicOps = new HBox(15, addBtn, subBtn, mulBtn, divBtn);
        basicOps.setAlignment(Pos.CENTER);

        // Scientific operations
        ComboBox<String> sciBox = new ComboBox<>();
        sciBox.getItems().addAll("Square Root", "Power");
        sciBox.setPromptText("Select Scientific Function");
        sciBox.setStyle("-fx-background-radius: 8px;");
        Button sciApply = createButton("Apply");

        HBox sciOps = new HBox(15, sciBox, sciApply);
        sciOps.setAlignment(Pos.CENTER);

        // Unit conversion
        ComboBox<String> convBox = new ComboBox<>();
        convBox.getItems().addAll("Celsius to Fahrenheit", "Fahrenheit to Celsius", "USD to INR", "INR to USD");
        convBox.setPromptText("Select Conversion");
        convBox.setStyle("-fx-background-radius: 8px;");
        Button convApply = createButton("Convert");

        HBox convOps = new HBox(15, convBox, convApply);
        convOps.setAlignment(Pos.CENTER);

        // Layout with colors
        VBox root = new VBox(20, title, numField1, numField2, basicOps, sciOps, convOps, resultLabel);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #7b2ff7, #f107a3);"
                + "-fx-background-radius: 15px;");

        // Event Handlers
        addBtn.setOnAction(e -> calculateBasic("+"));
        subBtn.setOnAction(e -> calculateBasic("-"));
        mulBtn.setOnAction(e -> calculateBasic("*"));
        divBtn.setOnAction(e -> calculateBasic("/"));

        sciApply.setOnAction(e -> calculateScientific(sciBox.getValue()));
        convApply.setOnAction(e -> calculateConversion(convBox.getValue()));

        // Scene
        Scene scene = new Scene(root, 500, 600);
        stage.setScene(scene);
        stage.setTitle("Stylish Calculator");
        stage.show();
    }

    private Button createButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #7b2ff7; -fx-font-size: 16px; -fx-font-weight: bold;"
                + "-fx-background-radius: 8px; -fx-border-radius: 8px; -fx-pref-width: 100px; -fx-pref-height: 40px;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #f0f0f0; -fx-text-fill: #7b2ff7; -fx-font-size: 16px; -fx-font-weight: bold;"
                + "-fx-background-radius: 8px; -fx-pref-width: 100px; -fx-pref-height: 40px;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #7b2ff7; -fx-font-size: 16px; -fx-font-weight: bold;"
                + "-fx-background-radius: 8px; -fx-pref-width: 100px; -fx-pref-height: 40px;"));
        return btn;
    }

    private void calculateBasic(String op) {
        try {
            double a = Double.parseDouble(numField1.getText());
            double b = Double.parseDouble(numField2.getText());
            double result = switch (op) {
                case "+" -> a + b;
                case "-" -> a - b;
                case "*" -> a * b;
                case "/" -> {
                    if (b == 0) throw new ArithmeticException("Cannot divide by zero");
                    yield a / b;
                }
                default -> 0;
            };
            resultLabel.setText("Result: " + result);
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void calculateScientific(String choice) {
        try {
            double a = Double.parseDouble(numField1.getText());
            double result = switch (choice) {
                case "Square Root" -> Math.sqrt(a);
                case "Power" -> Math.pow(a, Double.parseDouble(numField2.getText()));
                default -> 0;
            };
            resultLabel.setText("Result: " + result);
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void calculateConversion(String choice) {
        try {
            double value = Double.parseDouble(numField1.getText());
            double result = switch (choice) {
                case "Celsius to Fahrenheit" -> (value * 9 / 5) + 32;
                case "Fahrenheit to Celsius" -> (value - 32) * 5 / 9;
                case "USD to INR" -> value * 83;
                case "INR to USD" -> value / 83;
                default -> 0;
            };
            resultLabel.setText("Result: " + result);
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Error");
        alert.setContentText(message);
        alert.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
