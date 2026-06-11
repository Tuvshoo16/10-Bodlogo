package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller7005 {

    @FXML
    private Button button;

    @FXML
    private TextField inputX;

    @FXML
    private Label outputY;

    @FXML
    void onButtonClick(ActionEvent event) {
        int x = Integer.parseInt(inputX.getText());
            int y = 3 * x - 5;
            outputY.setText(String.valueOf(y));

    }

}
