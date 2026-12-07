package com.parking.controller;

import com.parking.model.ParkingRecord;
import com.parking.service.GateService;
import com.parking.service.ParkingService;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class EntryController {

    private final ParkingService parkingService = new ParkingService();
    private final GateService gateService = new GateService();

    @FXML
    private TextField vehicleNumberField;
    @FXML
    private Label gateStatusLabel;
    @FXML
    private Label resultLabel;

    @FXML
    private void initialize() {
        gateStatusLabel.textProperty().bind(Bindings.when(gateService.openProperty())
                .then("차단기 열림")
                .otherwise("차단기 닫힘"));
    }

    @FXML
    private void handleEntry() {
        ParkingRecord record;
        try {
            record = parkingService.enterVehicle(vehicleNumberField.getText());
        } catch (IllegalArgumentException | IllegalStateException exception) {
            resultLabel.setText(exception.getMessage());
            return;
        }

        gateService.openGate();
        resultLabel.setText(record.getCarNumber() + " 입차 승인 · 주차 공간 " + record.getSlotId());
    }

    @FXML
    private void handleExit() {
        if (!parkingService.exitVehicle(vehicleNumberField.getText())) {
            resultLabel.setText("출차하려면 현재 주차 중인 차량의 결제가 완료되어야 합니다.");
            return;
        }

        gateService.openGate();
        resultLabel.setText("출차가 승인되었습니다.");
    }
}
