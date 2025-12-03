package com.example;

import java.io.IOException;

import javafx.fxml.FXML;

public class SecondaryController {

    @FXML
    private void backToHome() throws IOException {
        App.setContentView("homeView");
    }
}