package com.tictactoe.ui;

import com.tictactoe.AppSession;
import com.tictactoe.ai.MinimaxAI;
import com.tictactoe.db.GameDAO;
import com.tictactoe.model.Game;
import com.tictactoe.model.User;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.HBox;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

import java.util.UUID;
import java.sql.Timestamp;

public class GameView {

    private VBox view;
    private char[] board;
    private Button[] buttons;
    private MinimaxAI ai;
    private Label statusLabel;
    private boolean isGameOver;
    private boolean isAITurn = false;
    private char human = 'X';
    private char computer = 'O';

    public GameView() {
        view = new VBox(20);
        view.setAlignment(Pos.CENTER);
        view.getStyleClass().add("container");

        ai = new MinimaxAI(computer, human);
        board = new char[]{' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
        isGameOver = false;

        statusLabel = new Label("Your Turn! Prove you can win.");
        statusLabel.getStyleClass().add("status-text");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);

        buttons = new Button[9];
        for (int i = 0; i < 9; i++) {
            final int index = i;
            Button btn = new Button("");
            btn.setPrefSize(120, 120);
            btn.getStyleClass().add("board-button");
            btn.setOnAction(e -> handleHumanMove(index));
            buttons[i] = btn;
            grid.add(btn, i % 3, i / 3);
        }

        HBox actions = new HBox(15);
        actions.setAlignment(Pos.CENTER);
        
        Button backButton = new Button("Dashboard");
        backButton.getStyleClass().add("action-button");
        backButton.setOnAction(e -> SceneManager.showDashboard());

        Button restartButton = new Button("Restart");
        restartButton.getStyleClass().add("action-button");
        restartButton.setOnAction(e -> SceneManager.showGame());

        actions.getChildren().addAll(restartButton, backButton);

        view.getChildren().addAll(statusLabel, grid, actions);
    }

    private void handleHumanMove(int index) {
        if (isGameOver || isAITurn || board[index] != ' ') return;

        board[index] = human;
        buttons[index].setText(String.valueOf(human));
        buttons[index].getStyleClass().add("human-move");

        if (checkGameState()) return;

        isAITurn = true;
        statusLabel.setText("System is calculating its move...");
        
        // Small delay for AI move to make it feel more natural
        PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
        pause.setOnFinished(e -> {
            handleAIMove();
            isAITurn = false;
        });
        pause.play();
    }

    private void handleAIMove() {
        if (isGameOver) return;

        int bestMove = ai.getBestMove(board);
        if (bestMove != -1) {
            board[bestMove] = computer;
            buttons[bestMove].setText(String.valueOf(computer));
            buttons[bestMove].getStyleClass().add("ai-move");
            
            checkGameState();
            if (!isGameOver) {
                statusLabel.setText("The system sees your trap! Your turn.");
            }
        }
    }

    private boolean checkGameState() {
        String outcome = null;
        if (checkWin(human)) {
            statusLabel.setText("You Win! Impossible!");
            outcome = "WIN";
            isGameOver = true;
        } else if (checkWin(computer)) {
            statusLabel.setText("You Lose. The system is unbeatable.");
            outcome = "LOSS";
            isGameOver = true;
        } else if (isBoardFull()) {
            statusLabel.setText("A flawless draw. Play again?");
            outcome = "DRAW";
            isGameOver = true;
        }

        if (isGameOver && outcome != null) {
            saveGameResult(outcome);
            return true;
        }
        return false;
    }

    private boolean checkWin(char player) {
        int[][] winConditions = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };

        for (int[] condition : winConditions) {
            if (board[condition[0]] == player &&
                board[condition[1]] == player &&
                board[condition[2]] == player) {
                return true;
            }
        }
        return false;
    }

    private boolean isBoardFull() {
        for (char c : board) {
            if (c == ' ') return false;
        }
        return true;
    }

    private void saveGameResult(String outcome) {
        User currentUser = AppSession.getInstance().getCurrentUser();
        if (currentUser != null) {
            Game game = new Game(
                UUID.randomUUID().toString(),
                currentUser.getUserId(),
                outcome,
                new Timestamp(System.currentTimeMillis())
            );
            GameDAO gameDAO = new GameDAO();
            gameDAO.saveGame(game);
        }
    }

    public Region getView() {
        return view;
    }
}
