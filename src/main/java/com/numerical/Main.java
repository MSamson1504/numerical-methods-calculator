package com.numerical;

import javafx.application.Application;
import javafx.stage.Stage;
import com.numerical.ui.NumericalMethodsUI;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        NumericalMethodsUI ui = new NumericalMethodsUI();
        ui.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}