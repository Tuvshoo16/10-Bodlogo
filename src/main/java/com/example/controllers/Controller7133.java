package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class Controller7133 {

    @FXML
    private Button btnTrip;

    @FXML
    private TextField example1;

    @FXML
    private TextField example2;

    @FXML
    private ToggleGroup filterGroup;

    @FXML
    private RadioButton radioPick1;

    @FXML
    private RadioButton radioPick2;

    @FXML
    private Label resultMinRub;

    @FXML
    void onButtonClick(ActionEvent event) {
        String inputText = "";
        if (radioPick1.isSelected()) {
            inputText = example1.getText();
        } else if (radioPick2.isSelected()) {
            inputText = example2.getText();
        } else {
            resultMinRub.setText("Сонго!");
            return;
        }
        try {
            String[] parts = inputText.trim().split("\\s+");
        
            if (parts.length < 4) {
                resultMinRub.setText("Алдаа!");
                return;
            }
            int n = Integer.parseInt(parts[0]);
            int m = Integer.parseInt(parts[1]);
            int a = Integer.parseInt(parts[2]);
            int b = Integer.parseInt(parts[3]);
            int totalCost;
            if (m * a <= b) {
                totalCost = n * a;
            } else {
                totalCost = (n / m) * b + Math.min((n % m) * a, b);
            }
            resultMinRub.setText(String.valueOf(totalCost));
        } catch (NumberFormatException e) {
            resultMinRub.setText("Буруу!");
        }
    }
}