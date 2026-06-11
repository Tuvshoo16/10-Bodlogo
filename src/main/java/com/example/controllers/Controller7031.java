package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller7031 {

    @FXML
    private Button btn;

    @FXML
    private TextField threeSides;

    @FXML
    private Label triangleArea;

    @FXML
    void onButtonClick(ActionEvent event) {
        try {
            String[] parts = threeSides.getText().trim().split("\\s+");
            if (parts.length < 3) {
                triangleArea.setText("3 талыг оруулна уу!");
                return;
            }
            double a = Double.parseDouble(parts[0]);
            double b = Double.parseDouble(parts[1]);
            double c = Double.parseDouble(parts[2]);
            if (a + b <= c || a + c <= b || b + c <= a) {
                triangleArea.setText("Гурвалжин үүсэхгүй!");
                return;
            }
            double p = (a + b + c) / 2.0;
            double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));
            triangleArea.setText(String.format("%.2f", area));
        } catch (NumberFormatException e) {
            triangleArea.setText("Буруу өгөгдөл!");
        }
    }

}
