package com.parking.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    // 요금 정산 및 결제 화면으로 이동
    @FXML
    private void openPayment(ActionEvent event) {

        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource(
                            "/com/parking/view/payment.fxml"
                    )
            );

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("요금 정산 및 결제");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 차량 위치 조회 화면으로 이동
    @FXML
    private void openLocation(ActionEvent event) {

        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource(
                            "/com/parking/view/vehicle-location.fxml"
                    )
            );

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("차량 위치 조회");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
