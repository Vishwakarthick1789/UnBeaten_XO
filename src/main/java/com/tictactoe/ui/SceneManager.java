package com.tictactoe.ui;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static Stage primaryStage;

    public static void setPrimaryStage(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("Tic-Tac-Toe Pro");
    }

    public static void showRegistration() {
        Scene scene = new Scene(new RegistrationView().getView(), 800, 600);
        scene.getStylesheets().add(SceneManager.class.getResource("/style.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void showDashboard() {
        Scene scene = new Scene(new DashboardView().getView(), 800, 600);
        scene.getStylesheets().add(SceneManager.class.getResource("/style.css").toExternalForm());
        primaryStage.setScene(scene);
    }

    public static void showGame() {
        Scene scene = new Scene(new GameView().getView(), 800, 600);
        scene.getStylesheets().add(SceneManager.class.getResource("/style.css").toExternalForm());
        primaryStage.setScene(scene);
    }
}
