package com.desktopapp.app;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class CalculatorController {
    @FXML
    private TextField display;

    private double firstOperand = 0;
    private String operator = "";
    private boolean start = true;

    @FXML
    private void handleNumberKey(String value) {
        if (start) {
            display.setText(value);
            start = false;
        } else {
            display.appendText(value);
        }
    }

    @FXML
    private void handleOperatorKey(String value) {
        if (!display.getText().isEmpty()) {
            firstOperand = Double.parseDouble(display.getText());
            operator = value;
            start = true;
        }
    }

    @FXML
    private void handleNumber(javafx.event.ActionEvent event) {
        String value = ((javafx.scene.control.Button) event.getSource()).getText();
        if (start) {
            display.setText(value);
            start = false;
        } else {

            display.appendText(value);
        }
    }

    @FXML
    private void handleOperator(javafx.event.ActionEvent event) {
        String value = ((javafx.scene.control.Button) event.getSource()).getText();
        if (!display.getText().isEmpty()) {
            firstOperand = Double.parseDouble(display.getText());
            operator = value;
            start = true;
        }
    }

    @FXML
    private void handleEquals() {
        if (operator.isEmpty() || display.getText().isEmpty())
            return;

        double secondOperand = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+" -> result = firstOperand + secondOperand;
            case "-" -> result = firstOperand - secondOperand;
            case "*" -> result = firstOperand * secondOperand;
            case "/" -> result = firstOperand / secondOperand;
        }

        display.setText(String.valueOf(result));
        operator = "";
        start = true;
    }

    @FXML
    private void handleClear() {
        display.setText("");
        operator = "";
        firstOperand = 0;
        start = true;
    }

    @FXML
    private void initialize() {
        display.setFocusTraversable(true);

        display.setOnKeyPressed(event -> {
            String key = event.getText();
            switch (key) {
                case "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" -> handleNumberKey(key);
                case "+", "-", "*", "/" -> handleOperatorKey(key);
                case "=" -> handleEquals();
                case "c", "C" -> handleClear();
                default -> {
                    if (event.getCode().toString().equals("ENTER")) {
                        handleEquals();
                    }
                }
            }
        });
    }
}
