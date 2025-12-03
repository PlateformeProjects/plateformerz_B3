package com.example.controllers;

import java.io.IOException;
import java.util.Optional;

import com.example.App;
import com.example.DAO.UserDAO;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class ConnectController {

    private boolean passwordVisible = false;

    @FXML
    public TextField usernameField;

    @FXML
    public PasswordField passwordField;

    @FXML
    private TextField passwordVisibleField;

    private final UserDAO userDAO;

    // ✅ Ajout pour permettre les assertions dans les tests
    public String registerStatus = "";
    public String loginStatus = "";
    
    public ConnectController() {
        this(new UserDAO());
    }

    // Constructeur utilisé pour injecter un mock dans les tests
    public ConnectController(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @FXML
    private void togglePasswordVisibility() {
        if (passwordVisible) {
            // Passer en mode masqué
            passwordField.setText(passwordVisibleField.getText());
            passwordVisibleField.setVisible(false);
            passwordVisibleField.setManaged(false);
            passwordField.setVisible(true);
            passwordField.setManaged(true);
            passwordVisible = false;
        } else {
            // Passer en mode visible
            passwordVisibleField.setText(passwordField.getText());
            passwordField.setVisible(false);
            passwordField.setManaged(false);
            passwordVisibleField.setVisible(true);
            passwordVisibleField.setManaged(true);
            passwordVisible = true;
        }
    }

    @FXML
    public void connection() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        boolean successLogin = userDAO.login(username, password);

        if (successLogin) {
            loginStatus = "success"; 
            Alert infoAlert = new Alert(AlertType.INFORMATION);
            infoAlert.setTitle("Success");
            infoAlert.setHeaderText("Login successfully");
            infoAlert.setContentText("You are now connected!");
            Optional<ButtonType> result = infoAlert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                App.setContentView("dashboardView");
            }

        } else {
            loginStatus = "error"; 
            Alert errorAlert = new Alert(AlertType.ERROR);
            errorAlert.setTitle("Failure");
            errorAlert.setHeaderText("Login failure");
            errorAlert.setContentText("Wrong credentials");
            errorAlert.showAndWait();
        }
    }

    @FXML
    public void register() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        try {
            boolean insertSuccess = userDAO.insertUser(username, password);

            if (insertSuccess) {
                registerStatus = "success"; 
                Alert infoAlert = new Alert(AlertType.INFORMATION);
                infoAlert.setTitle("Success");
                infoAlert.setHeaderText("Register successfully");
                infoAlert.setContentText("You are now registered!");
                infoAlert.showAndWait();

            } else {
                registerStatus = "error"; 
                Alert errorAlert = new Alert(AlertType.ERROR);
                errorAlert.setTitle("Failure");
                errorAlert.setHeaderText("Register failure");
                errorAlert.setContentText("Oops... Something went wrong");
                errorAlert.showAndWait();
            }
        } catch (Exception e) {
            registerStatus = "exception"; 
            Alert errorAlert = new Alert(AlertType.ERROR);
            errorAlert.setTitle("Exception");
            errorAlert.setHeaderText("An exception occurred");
            errorAlert.setContentText(e.getMessage());
            errorAlert.showAndWait();
        }
    }

    @FXML
    private void backToHome() throws IOException {
        App.setContentView("homeView");
    }
}
