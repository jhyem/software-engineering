package com.parking.controller;

import com.parking.service.LocationService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class VehicleLocationController {

    @FXML
    private TextField carNumberField;

    @FXML
    private Label resultCarNumber;

    @FXML
    private Label resultZone;

    @FXML
    private Label resultSlot;

    @FXML
    private Label resultStatus;

    private final LocationService locationService =
            new LocationService();

    // 차량 위치 조회
    @FXML
    private void handleSearch() {

        String carNumber = carNumberField.getText().trim();

        if (carNumber.isEmpty()) {
            showMessage("차량 번호를 입력하세요.");
            return;
        }

        String location =
                locationService.findVehicleLocation(carNumber);

        if (location.equals("주차 중인 차량을 찾을 수 없습니다.")) {
            resultCarNumber.setText(carNumber);
            resultZone.setText("-");
            resultSlot.setText("-");
            resultStatus.setText("주차 중이 아님");

            showMessage(location);
            return;
        }

        // 조회 결과 표시
        String[] locationInfo = location.split(" ");

        resultCarNumber.setText(carNumber);
        resultZone.setText(locationInfo[0]);
        resultSlot.setText(locationInfo[1]);
        resultStatus.setText("주차 중");
    }

    // 메인 화면으로 돌아가기
    @FXML
    private void handleBack() {

        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource(
                            "/com/parking/view/main.fxml"
                    )
            );

            Stage stage = (Stage) carNumberField.getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Smart Parking System");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("안내");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
