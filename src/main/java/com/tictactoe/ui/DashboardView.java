package com.tictactoe.ui;

import com.tictactoe.AppSession;
import com.tictactoe.db.GameDAO;
import com.tictactoe.model.User;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.HBox;

import java.util.Map;

public class DashboardView {

    private VBox view;

    public DashboardView() {
        view = new VBox(30);
        view.setAlignment(Pos.CENTER);
        view.getStyleClass().add("container");

        User currentUser = AppSession.getInstance().getCurrentUser();
        
        Label title = new Label("Welcome back, " + (currentUser != null ? currentUser.getName() : "Player"));
        title.getStyleClass().add("title");

        GameDAO gameDAO = new GameDAO();
        Map<String, Integer> stats = gameDAO.getUserStats(currentUser != null ? currentUser.getUserId() : "");

        VBox statsBox = new VBox(15);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.getStyleClass().add("stats-box");

        Label totalLabel = new Label("Total Matches: " + stats.get("TOTAL"));
        Label winLabel = new Label("Wins: " + stats.get("WIN"));
        winLabel.getStyleClass().add("win-text");
        Label lossLabel = new Label("Losses: " + stats.get("LOSS"));
        lossLabel.getStyleClass().add("loss-text");
        Label drawLabel = new Label("Draws: " + stats.get("DRAW"));
        drawLabel.getStyleClass().add("draw-text");

        statsBox.getChildren().addAll(totalLabel, winLabel, lossLabel, drawLabel);

        Button playButton = new Button("Start New Game");
        playButton.getStyleClass().add("action-button");
        playButton.setOnAction(e -> SceneManager.showGame());

        view.getChildren().addAll(title, statsBox, playButton);
    }

    public Region getView() {
        return view;
    }
}
