package com.example.controllers;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Arrays;

public class Controller7182 {

    @FXML
    private Button btnCalculate;

    @FXML
    private ChoiceBox<String> choiceBoxSelect;

    @FXML
    private Label lblResult;

    @FXML
    private TextField txtExample1;

    @FXML
    private TextField txtExample2;

    @FXML
    private TextField txtExample3;
    private final int[] rides = {1, 5, 10, 20, 60};
    private final int[] costs = {15, 70, 125, 230, 440};
    @FXML
    public void initialize() {
        choiceBoxSelect.setItems(FXCollections.observableArrayList("Жишээ 1", "Жишээ 2", "Жишээ 3"));
        choiceBoxSelect.setValue("Жишээ 1");
    }
    @FXML
    void onCalculateClick(ActionEvent event) {
        String selected = choiceBoxSelect.getValue();
        String inputStr = "";
        if ("Жишээ 1".equals(selected)) {
            inputStr = txtExample1.getText();
        } else if ("Жишээ 2".equals(selected)) {
            inputStr = txtExample2.getText();
        } else if ("Жишээ 3".equals(selected)) {
            inputStr = txtExample3.getText();
        }
        if (inputStr == null || inputStr.trim().isEmpty()) {
            lblResult.setText("Сонгосон талбар хоосон байна!");
            return;
        }
        try {
            int n = Integer.parseInt(inputStr.trim());
            if (n <= 0) {
                lblResult.setText("0-ээс их тоо оруулна уу!");
                return;
            }
            int maxLimit = n + 60;
            int[] dp = new int[maxLimit + 1];
            int[][] countTracker = new int[maxLimit + 1][5];
            Arrays.fill(dp, Integer.MAX_VALUE);
            dp[0] = 0;
            for (int i = 0; i <= maxLimit; i++) {
                if (dp[i] == Integer.MAX_VALUE) continue;

                for (int j = 0; j < 5; j++) {
                    if (i + rides[j] <= maxLimit) {
                        int nextCost = dp[i] + costs[j];
                        if (nextCost < dp[i + rides[j]]) {
                            dp[i + rides[j]] = nextCost;
                            System.arraycopy(countTracker[i], 0, countTracker[i + rides[j]], 0, 5);
                            countTracker[i + rides[j]][j]++;
                        }
                    }
                }
            }
            int minCost = Integer.MAX_VALUE;
            int bestIndex = n;
            for (int i = n; i <= maxLimit; i++) {
                if (dp[i] < minCost) {
                    minCost = dp[i];
                    bestIndex = i;
                }
            }
            int[] finalCounts = countTracker[bestIndex];
            String resultStr = String.format("%d %d %d %d %d", 
                    finalCounts[0], finalCounts[1], finalCounts[2], finalCounts[3], finalCounts[4]);
            lblResult.setText(resultStr);
        } catch (NumberFormatException e) {
            lblResult.setText("Зөвхөн бүхэл тоо оруулна уу!");
        }
    }
}