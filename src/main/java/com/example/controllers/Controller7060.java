package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller7060 {

    @FXML
    private Button btnRise;

    @FXML
    private Label txtBig;

    @FXML
    private TextField txtSmall;

    @FXML
    void onActionClick(ActionEvent event) {
        String input = txtSmall.getText();
        if (input != null && !input.trim().isEmpty()) {
            txtBig.setText(input.toUpperCase());
        } else {
            txtBig.setText("Үсэг оруулна уу!");
        }
    }

}
