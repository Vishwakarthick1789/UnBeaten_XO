package com.tictactoe;

import com.tictactoe.ui.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        SceneManager.setPrimaryStage(primaryStage);
        // Start by showing the registration view
        SceneManager.showRegistration();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
