package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller7017 {

    @FXML
    private Button btn;

    @FXML
    private TextField txtMonth;

    @FXML
    private Label yearMonth;

    @FXML
    void onButtonClick(ActionEvent event) {
        try {
            int totalMonths = Integer.parseInt(txtMonth.getText().trim());
            int years = totalMonths / 12;
            int months = totalMonths % 12;
            yearMonth.setText(years + " жил " + months + " сар");
        } catch (NumberFormatException e) {
            yearMonth.setText("Тоо оруулна уу!");
        }
    }

}
