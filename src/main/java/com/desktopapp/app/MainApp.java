package com.desktopapp.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import java.io.IOException;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainView.fxml"));
        Scene scene = new Scene(loader.load(), 400, 300);
        String cssPath = getClass().getResource("/css/style.css").toExternalForm();
        scene.getStylesheets().add(cssPath);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.R && !e.isShiftDown()) {
                scene.getStylesheets().clear();
                scene.getStylesheets().add(cssPath);
                System.out.println("🎨 CSS aggiornato!");
            }
        });
        primaryStage.setTitle("La mia prima App JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
