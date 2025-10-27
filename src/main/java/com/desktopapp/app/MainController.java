package com.desktopapp.app;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class MainController {

    @FXML
    private Label label;

    @FXML
    private StackPane centerPane;

    @FXML
    private void handleButtonClick() {
        label.setText("Hai cliccato il pulsante!");
    }

    @FXML
    private void openCalculator() {
        try {
            Node calculator = FXMLLoader.load(getClass().getResource("/fxml/CalculatorView.fxml"));
            centerPane.getChildren().clear();
            centerPane.getChildren().add(calculator);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
