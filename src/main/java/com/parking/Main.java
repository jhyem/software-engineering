package com.parking;

import com.parking.data.ParkingData;
import com.parking.data.ParkingInitializer;
import com.parking.model.ParkingSlot;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label label = new Label("JavaFX 실행 성공!");

        StackPane root = new StackPane(label);
        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Smart Parking System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {

        // 초기 주차 공간 생성
        ParkingInitializer.initializeParkingSlots();

        // 초기 데이터 확인
        System.out.println("===== 주차 공간 초기화 확인 =====");
        System.out.println("전체 주차 공간: "
                + ParkingData.getSlotList().size());

        for (ParkingSlot slot : ParkingData.getSlotList()) {
            System.out.println(
                    slot.getSlotId() + " | "
                            + slot.getZone() + " | "
                            + (slot.isOccupied() ? "주차 중" : "빈 공간")
            );
        }

        // JavaFX 실행
        launch(args);
    }
}
