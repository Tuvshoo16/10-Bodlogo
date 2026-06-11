package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller7120 {

    @FXML
    private Button btnCheck;

    @FXML
    private Label result;

    @FXML
    private TextField triangleSides;

    @FXML
    void onCheckClick(ActionEvent event) {
        try {
            String[] parts = triangleSides.getText().trim().split("\\s+");
            if (parts.length < 3) {
                result.setText("3 талыг оруулна уу!");
                return;
            }
            int a = Integer.parseInt(parts[0]);
            int b = Integer.parseInt(parts[1]);
            int c = Integer.parseInt(parts[2]);
            if (a <= 0 || b <= 0 || c <= 0) {
                result.setText("Натурал тоо оруулна уу!");
                return;
            }
            if ((a + b > c) && (a + c > b) && (b + c > a)) {
                result.setText("YES");
            } else {
                result.setText("NO");
            }
        } catch (NumberFormatException e) {
            result.setText("Буруу өгөгдөл!");
        }
    }
}


