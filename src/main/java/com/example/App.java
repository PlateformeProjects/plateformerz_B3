package com.example;

import java.io.IOException;

import com.example.controllers.TemplateBaseController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    public static TemplateBaseController baseController;

    @Override
    public void start(Stage stage) throws IOException {
        
        FXMLLoader baseLoader = new FXMLLoader(App.class.getResource("templateBaseView.fxml"));
        Parent baseRoot = baseLoader.load();

        baseController = baseLoader.getController();

        // Charger la vue spécifique à afficher dans le layout (par exemple homeView)
        Parent homeView = loadFXML("homeView");
        baseController.setContent(homeView);

        scene = new Scene(baseRoot, 950, 550);

        stage.initStyle(StageStyle.UNDECORATED);

        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.setScene(scene);
        stage.show();
    }

    public static void setContentView(String fxml) throws IOException {
        Parent view = loadFXML(fxml);
        baseController.setContent(view);
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}