package com.parking.controller;

import com.parking.model.Payment;
import com.parking.service.PaymentService;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class PaymentController {

    @FXML
    private TextField carNumberField;

    @FXML
    private Label parkingTimeLabel;

    @FXML
    private Label feeLabel;

    @FXML
    private Label resultLabel;

    private final PaymentService paymentService = new PaymentService();

    // 차량 번호 조회 및 요금 표시
    @FXML
    private void handleSearch() {

        String carNumber = carNumberField.getText().trim();

        if (carNumber.isEmpty()) {
            showMessage("차량 번호를 입력하세요.");
            return;
        }

        try {
            String parkingTime =
                    paymentService.getParkingDuration(carNumber);

            int fee = paymentService.getParkingFee(carNumber);

            parkingTimeLabel.setText(parkingTime);
            feeLabel.setText(String.format("%,d원", fee));
            resultLabel.setText("결제 대기 중");

        } catch (IllegalArgumentException | IllegalStateException e) {
            parkingTimeLabel.setText("-");
            feeLabel.setText("-");
            resultLabel.setText("요금 조회 실패");
            showMessage(e.getMessage());
        }
    }

    // 결제 처리
    private void handlePayment(String paymentMethod) {

        String carNumber = carNumberField.getText().trim();

        if (carNumber.isEmpty()) {
            showMessage("먼저 차량 번호를 입력하세요.");
            return;
        }

        try {
            Payment payment = paymentService.processPayment(
                    carNumber, paymentMethod
            );

            resultLabel.setText(
                    payment.getPaymentMethod() + " 결제 완료"
            );

            feeLabel.setText(
                    String.format("%,d원", payment.getAmount())
            );

        } catch (IllegalArgumentException | IllegalStateException e) {
            showMessage(e.getMessage());
        }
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

    @FXML
    private void handleCashPayment() {
        handlePayment("현금");
    }

    @FXML
    private void handleCardPayment() {
        handlePayment("카드");
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("안내");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
