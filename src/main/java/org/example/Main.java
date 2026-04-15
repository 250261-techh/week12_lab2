package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.*;
import java.util.Scanner;

public class Main extends Application {

    private Stage stage;
    private final String File = "users.txt";

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        showLoginScene();
    }

    private void showLoginScene() {
        StackPane topBar = new StackPane();
        topBar.setPrefHeight(100);
        topBar.setStyle("-fx-background-color: #2980B9;");
        Text title = new Text("Welcome Back");
        title.setFill(Color.WHITE);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        topBar.getChildren().add(title);

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setVgap(15);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));

        TextField username = new TextField();
        username.setPromptText("Username or Email");
        username.setPrefWidth(250);

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Button signup = new Button("No account?");
        Button login = new Button("LOGIN");
        login.setPrefWidth(100);
        login.setStyle("-fx-background-color: #2980B9; -fx-text-fill: white;");
        Label statusLabel = new Label();
        gridPane.add(username, 0, 0, 2, 1);
        gridPane.add(password, 0, 1, 2, 1);
        gridPane.add(signup, 0, 2);
        gridPane.add(login, 1, 2);
        gridPane.add(statusLabel, 0, 3, 2, 1);

        signup.setOnAction(e -> showSignupScene());

        login.setOnAction(e -> {
            if (checkCredentials(username.getText(), password.getText())) {
                statusLabel.setText("Login Successful "+username.getText());
                statusLabel.setTextFill(Color.GREEN);
            } else {
                statusLabel.setText("Invalid Username or Password.");
                statusLabel.setTextFill(Color.RED);
            }
        });

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(gridPane);
        root.setStyle("-fx-background-color: #ECF0F1;");

        Scene scene = new Scene(root, 800, 600);
        stage.setTitle("Login Page");
        stage.setScene(scene);
        stage.show();
    }

    private void showSignupScene() {
        StackPane topBar = new StackPane();
        topBar.setPrefHeight(100);
        topBar.setStyle("-fx-background-color: #27AE60;");
        Text title = new Text("Create New Account");
        title.setFill(Color.WHITE);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        topBar.getChildren().add(title);

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setVgap(15);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));

        TextField newUser = new TextField();
        newUser.setPromptText("New Username");
        newUser.setPrefWidth(250);

        PasswordField newPass = new PasswordField();
        newPass.setPromptText("New Password");

        Button register = new Button("REGISTER");
        register.setPrefWidth(100);
        register.setStyle("-fx-background-color: #27AE60; -fx-text-fill: white;");

        Button back = new Button("Back to Login");

        Label statusLabel = new Label();

        gridPane.add(newUser, 0, 0, 2, 1);
        gridPane.add(newPass, 0, 1, 2, 1);
        gridPane.add(back, 0, 2);
        gridPane.add(register, 1, 2);
        gridPane.add(statusLabel, 0, 3, 2, 1);

        back.setOnAction(e -> showLoginScene());

        register.setOnAction(e -> {
            String u = newUser.getText();
            String p = newPass.getText();
            if (u.isEmpty() || p.isEmpty()) {
                statusLabel.setText("Fields cannot be empty.");
                statusLabel.setTextFill(Color.RED);
            } else {
                saveCredentials(u, p);
                statusLabel.setText("Account created! You can now login.");
                statusLabel.setTextFill(Color.GREEN);
            }
        });

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(gridPane);
        root.setStyle("-fx-background-color: #ECF0F1;");

        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
    }

    private void saveCredentials(String user, String pass) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(File, true))) {
            writer.write(user + "," + pass);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean checkCredentials(String user, String pass) {
        File file = new File(File);
        if (!file.exists()) return false;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] details = line.split(",");
                if (details.length == 2 && details[0].equals(user) && details[1].equals(pass)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void main(String[] args) {
        launch(args);
    }
}