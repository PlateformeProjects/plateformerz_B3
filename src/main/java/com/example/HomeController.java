package com.example;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class HomeController {

    @FXML
    private ImageView logoImageView;

    @FXML
    private Button closeButton;

    @FXML
    private void switchLoginView() throws IOException {
        App.setContentView("loginView");
    }
    
    @FXML
    private void switchToRegisterView() throws IOException {
        App.setContentView("registerView");
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void initialize() {
        Image logo = new Image(getClass().getResource("/images/logo.png").toExternalForm(), 
                           100, 
                           100, 
                           true,  
                            true   
        );
        logoImageView.setImage(logo);
    }
}
