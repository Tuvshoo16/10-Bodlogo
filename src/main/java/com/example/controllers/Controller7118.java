package com.example.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller7118 {

    @FXML
    private Button btnDay;

    @FXML
    private TextField intDay;

    @FXML
    private Label txtDay;

    @FXML
    void onButtonClick(ActionEvent event) {
        try {
            int dayNumber = Integer.parseInt(intDay.getText().trim());
        
            String dayName;
            switch (dayNumber) {
                case 1: dayName = "Monday";    break;
                case 2: dayName = "Tuesday";   break;
                case 3: dayName = "Wednesday"; break;
                case 4: dayName = "Thursday";  break;
                case 5: dayName = "Friday";    break;
                case 6: dayName = "Saturday";  break;
                case 7: dayName = "Sunday";    break;
                default: 
                    dayName = "1-7 хооронд тоо оруулна уу!"; 
                    break;
            }
            txtDay.setText(dayName);
        } catch (NumberFormatException e) {
            txtDay.setText("Тоо оруулна уу!");
        }
    }

}
