package com.tictactoe.ui;

import com.tictactoe.AppSession;
import com.tictactoe.db.UserDAO;
import com.tictactoe.model.User;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;
import javafx.animation.PauseTransition;
import javafx.animation.FadeTransition;
import javafx.util.Duration;

import java.util.UUID;

public class RegistrationView {

    private VBox view;

    public RegistrationView() {
        view = new VBox(15);
        view.setAlignment(Pos.CENTER);
        view.getStyleClass().add("container");

        Label title = new Label("Create Your Profile");
        title.getStyleClass().add("title");

        TextField nameField = new TextField();
        nameField.setPromptText("Username");
        nameField.setMaxWidth(300);

        TextField emailField = new TextField();
        emailField.setPromptText("Email Address");
        emailField.setMaxWidth(300);

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        passField.setMaxWidth(300);

        TextField ageField = new TextField();
        ageField.setPromptText("Age");
        ageField.setMaxWidth(300);

        TextField placeField = new TextField();
        placeField.setPromptText("City / Location");
        placeField.setMaxWidth(300);

        Button registerButton = new Button("Register & Play");
        registerButton.getStyleClass().add("action-button");
        
        Label statusLabel = new Label();
        statusLabel.getStyleClass().add("error-text");

        registerButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String pass = passField.getText().trim();
            String ageStr = ageField.getText().trim();
            String place = placeField.getText().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || ageStr.isEmpty() || place.isEmpty()) {
                statusLabel.setText("Please fill all fields.");
                statusLabel.getStyleClass().remove("success-text");
                statusLabel.getStyleClass().add("error-text");
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageStr);
            } catch (NumberFormatException ex) {
                statusLabel.setText("Age must be a number.");
                statusLabel.getStyleClass().remove("success-text");
                statusLabel.getStyleClass().add("error-text");
                return;
            }

            // Interactive Transition
            nameField.setDisable(true);
            emailField.setDisable(true);
            passField.setDisable(true);
            ageField.setDisable(true);
            placeField.setDisable(true);
            registerButton.setDisable(true);
            
            statusLabel.getStyleClass().remove("error-text");
            statusLabel.getStyleClass().add("success-text");
            statusLabel.setText("Authenticating and connecting to servers...");

            // Simulate network delay and animation
            PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
            pause.setOnFinished(event -> {
                String userId = UUID.randomUUID().toString();
                User user = new User(userId, name, email, pass, age, place);
                
                UserDAO userDAO = new UserDAO();
                if (userDAO.saveUser(user)) {
                    AppSession.getInstance().setCurrentUser(user);
                    
                    statusLabel.setText("Profile Created Successfully! Redirecting...");
                    
                    // Fade out transition
                    FadeTransition fade = new FadeTransition(Duration.seconds(1.0), view);
                    fade.setFromValue(1.0);
                    fade.setToValue(0.0);
                    fade.setOnFinished(f -> SceneManager.showDashboard());
                    fade.play();
                } else {
                    statusLabel.setText("Registration failed. Email might already exist.");
                    statusLabel.getStyleClass().remove("success-text");
                    statusLabel.getStyleClass().add("error-text");
                    
                    // Re-enable inputs
                    nameField.setDisable(false);
                    emailField.setDisable(false);
                    passField.setDisable(false);
                    ageField.setDisable(false);
                    placeField.setDisable(false);
                    registerButton.setDisable(false);
                }
            });
            pause.play();
        });

        view.getChildren().addAll(title, nameField, emailField, passField, ageField, placeField, registerButton, statusLabel);
    }

    public Region getView() {
        return view;
    }
}
