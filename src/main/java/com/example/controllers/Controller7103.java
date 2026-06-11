package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller7103 {

    @FXML
    private Button btnFindHighest;

    @FXML
    private Label intHighest;

    @FXML
    private TextField threeInt;

    @FXML
    void onButtonClick(ActionEvent event) {
        try {
            String[] parts = threeInt.getText().trim().split("\\s+");
            if (parts.length < 3) {
                intHighest.setText("3 тоо оруулна уу!");
                return;
            }
            int a = Integer.parseInt(parts[0]);
            int b = Integer.parseInt(parts[1]);
            int c = Integer.parseInt(parts[2]);
            int max = Math.max(a, Math.max(b, c));
            intHighest.setText(String.valueOf(max));
        } catch (NumberFormatException e) {
            intHighest.setText("Буруу өгөгдөл!");
        }
    }

}
