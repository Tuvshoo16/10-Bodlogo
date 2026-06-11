package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller7070 {

    @FXML
    private Button btnAdd;

    @FXML
    private TextField intNatural;

    @FXML
    private Label result;

    @FXML
    void onActionClick(ActionEvent event) {
        try {
            long n = Long.parseLong(intNatural.getText().trim());
            if (n < 1) {
                result.setText("Натурал тоо оруулна уу!");
                return;
            }
            long sum = n * (n + 1) / 2;
            result.setText(String.valueOf(sum));
        } catch (NumberFormatException e) {
            result.setText("Буруу өгөгдөл!");
        }
    }

}
