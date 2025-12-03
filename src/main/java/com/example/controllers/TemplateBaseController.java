package com.example.controllers;



import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class TemplateBaseController {

    @FXML
    private HBox titleBar;

    private double xOffset = 0;
    private double yOffset = 0;

    @FXML
    private StackPane contentArea;

    public void setContent(Node node) {
        contentArea.getChildren().setAll(node);
    }

    @FXML
    private void handleClose() {
        System.exit(0);
    }

    public void initialize() {
        titleBar.setOnMousePressed(event -> {
            xOffset = event.getSceneX();
            yOffset = event.getSceneY();
        });

        titleBar.setOnMouseDragged(event -> {
            Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
            stage.setX(event.getScreenX() - xOffset);
            stage.setY(event.getScreenY() - yOffset);
        });
    }

}
