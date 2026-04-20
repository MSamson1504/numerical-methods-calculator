package com.numerical.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;
import com.numerical.methods.*;
import com.numerical.utils.*;

public class NumericalMethodsUI {
    private Stage primaryStage;
    private ComboBox<String> methodDropdown;
    private TextField equationInput;
    private TextField[] paramFields = new TextField[4];
    private TextArea resultsTextArea;
    private Label statusLabel;

    public void show() {
        primaryStage = new Stage();
        primaryStage.setTitle("Numerical Methods Calculator");
        primaryStage.setScene(new Scene(createMainLayout(), 800, 600));
        primaryStage.show();
    }

    private BorderPane createMainLayout() {
        BorderPane layout = new BorderPane();
        layout.setTop(createTopSection());
        layout.setCenter(createCenterSection());
        layout.setBottom(createBottomSection());
        return layout;
    }

    private HBox createTopSection() {
        HBox topSection = new HBox();
        Label title = new Label("Numerical Methods");
        methodDropdown = new ComboBox<>();
        methodDropdown.getItems().addAll("Bisection", "Regula-Falsi", "Secant", "Newton", "Gauss-Jacobi", "Gauss-Seidel", "Simpson's Rule", "Trapezoidal Rule");
        methodDropdown.setOnAction(e -> updateParameterLabels());
        topSection.getChildren().addAll(title, methodDropdown);
        HBox.setMargin(title, new Insets(10));
        HBox.setMargin(methodDropdown, new Insets(10));
        return topSection;
    }

    private VBox createCenterSection() {
        VBox centerSection = new VBox();
        centerSection.setPadding(new Insets(10));

        // Left VBox for equation input
        VBox leftVBox = new VBox();
        equationInput = new TextField();
        leftVBox.getChildren().add(new Label("Equation:"));
        leftVBox.getChildren().add(equationInput);

        // Parameter fields
        for (int i = 0; i < paramFields.length; i++) {
            paramFields[i] = new TextField();
            leftVBox.getChildren().add(new Label("Parameter " + (i + 1) + ":"));
            leftVBox.getChildren().add(paramFields[i]);
        }
        Button calculateButton = new Button("Calculate");
        calculateButton.setOnAction(e -> performCalculation());
        Button loadSampleButton = new Button("Load Sample");
        loadSampleButton.setOnAction(e -> loadSampleEquation());

        leftVBox.getChildren().addAll(calculateButton, loadSampleButton);
        VBox.setVgrow(leftVBox, Priority.ALWAYS);

        // Right VBox for results
        VBox rightVBox = new VBox();
        resultsTextArea = new TextArea();
        resultsTextArea.setEditable(false);
        rightVBox.getChildren().add(new Label("Results:"));
        rightVBox.getChildren().add(resultsTextArea);

        centerSection.getChildren().addAll(leftVBox, rightVBox);
        return centerSection;
    }

    private HBox createBottomSection() {
        HBox bottomSection = new HBox();
        statusLabel = new Label("Status: Ready");
        bottomSection.getChildren().add(statusLabel);
        return bottomSection;
    }

    private void updateParameterLabels() {
        String selectedMethod = methodDropdown.getValue();
        // Update parameter labels based on selected method (implement logic)
    }

    private void performCalculation() {
        String selectedMethod = methodDropdown.getValue();
        // Call appropriate methods from RootFinding, LinearSystems, Integration classes (implement logic)
        // Display results
        displayResults();
    }

    private void displayResults() {
        // Format and display the iteration table in resultsTextArea (implement logic)
    }

    private void loadSampleEquation() {
        String[] sampleEquations = {"x^2 - 4", "sin(x) - x/2", "e^x - 3"};
        equationInput.setText(sampleEquations[(int)(Math.random() * sampleEquations.length)]);
    }
}