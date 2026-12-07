package com.parking.controller;

import com.parking.data.ParkingData;
import com.parking.model.ParkingRecord;
import com.parking.model.ParkingSlot;
import com.parking.service.GateService;
import com.parking.service.ParkingService;
import com.parking.service.ParkingSlotService;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

import java.util.LinkedHashMap;
import java.util.Map;

public class EntryController {

    private final ParkingService parkingService = new ParkingService();
    private final ParkingSlotService parkingSlotService = new ParkingSlotService();
    private final GateService gateService = new GateService();

    @FXML
    private TextField vehicleNumberField;
    @FXML
    private Label gateStatusLabel;
    @FXML
    private Label resultLabel;

    @FXML
    private Label parkingCountLabel;
    @FXML
    private GridPane parkingGrid;

    @FXML
    private void initialize() {
        gateStatusLabel.textProperty().bind(Bindings.when(gateService.openProperty())
                .then("차단기 열림")
                .otherwise("차단기 닫힘"));
        refreshParkingStatus();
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
        refreshParkingStatus();
        resultLabel.setText(record.getCarNumber() + " 입차 승인 · 주차 공간 " + record.getSlotId());
    }

    @FXML
    private void handleExit() {
        if (!parkingService.exitVehicle(vehicleNumberField.getText())) {
            resultLabel.setText("출차하려면 현재 주차 중인 차량의 결제가 완료되어야 합니다.");
            return;
        }

        gateService.openGate();
        refreshParkingStatus();
        resultLabel.setText("출차가 승인되었습니다.");
    }

    private void refreshParkingStatus() {
        int total = parkingSlotService.getTotalCount();
        int available = parkingSlotService.getAvailableCount();
        parkingCountLabel.setText(String.format("전체 %d칸  ·  사용 중 %d칸  ·  잔여 %d칸",
                total, total - available, available));

        parkingGrid.getChildren().clear();
        Map<String, Integer> rowByZone = new LinkedHashMap<>();
        Map<String, Integer> slotsByZone = new LinkedHashMap<>();
        for (ParkingSlot slot : ParkingData.getSlotList()) {
            String zone = slot.getZone();
            int row = rowByZone.computeIfAbsent(zone, name -> {
                int zoneRow = rowByZone.size();
                parkingGrid.add(new Label(name), 0, zoneRow);
                return zoneRow;
            });
            int column = slotsByZone.merge(zone, 1, Integer::sum);
            String status = slot.isOccupied() ? "사용 중" : "빈자리";
            Label slotLabel = new Label(slot.getSlotId() + "\n" + status);
            slotLabel.setStyle(slot.isOccupied()
                    ? "-fx-background-color: #ffedd5; -fx-padding: 5;"
                    : "-fx-background-color: #dcfce7; -fx-padding: 5;");
            parkingGrid.add(slotLabel, column, row);
        }
    }
}
