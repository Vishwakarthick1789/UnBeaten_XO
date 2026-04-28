package com.tictactoe.ui;

import com.tictactoe.AppSession;
import com.tictactoe.db.UserDAO;
import com.tictactoe.model.User;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;

import java.util.UUID;

public class RegistrationView {

    private VBox view;

    public RegistrationView() {
        view = new VBox(20);
        view.setAlignment(Pos.CENTER);
        view.getStyleClass().add("container");

        Label title = new Label("Welcome to Tic-Tac-Toe Pro");
        title.getStyleClass().add("title");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter your Name");
        nameField.setMaxWidth(300);

        TextField ageField = new TextField();
        ageField.setPromptText("Enter your Age");
        ageField.setMaxWidth(300);

        TextField placeField = new TextField();
        placeField.setPromptText("Enter your City/Place");
        placeField.setMaxWidth(300);

        Button registerButton = new Button("Register & Play");
        registerButton.getStyleClass().add("action-button");
        
        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error-text");

        registerButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String ageStr = ageField.getText().trim();
            String place = placeField.getText().trim();

            if (name.isEmpty() || ageStr.isEmpty() || place.isEmpty()) {
                errorLabel.setText("Please fill all fields.");
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageStr);
            } catch (NumberFormatException ex) {
                errorLabel.setText("Age must be a number.");
                return;
            }

            String userId = UUID.randomUUID().toString();
            User user = new User(userId, name, age, place);
            
            UserDAO userDAO = new UserDAO();
            if (userDAO.saveUser(user)) {
                AppSession.getInstance().setCurrentUser(user);
                SceneManager.showDashboard();
            } else {
                errorLabel.setText("Registration failed. Please check DB connection.");
            }
        });

        view.getChildren().addAll(title, nameField, ageField, placeField, registerButton, errorLabel);
    }

    public Region getView() {
        return view;
    }
}
