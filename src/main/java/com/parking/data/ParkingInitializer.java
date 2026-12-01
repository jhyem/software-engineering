package com.parking.data;

import com.parking.model.ParkingSlot;

public class ParkingInitializer {

    // 초기 주차 공간 생성
    public static void initializeParkingSlots() {

        // 이미 초기화된 경우 중복 생성 방지
        if (!ParkingData.getSlotList().isEmpty()) {
            return;
        }

        // A구역 10개
        for (int i = 1; i <= 10; i++) {
            ParkingData.getSlotList().add(
                    new ParkingSlot(String.format("A-%02d", i), "A구역")
            );
        }

        // B구역 10개
        for (int i = 1; i <= 10; i++) {
            ParkingData.getSlotList().add(
                    new ParkingSlot(String.format("B-%02d", i), "B구역")
            );
        }

        // C구역 10개
        for (int i = 1; i <= 10; i++) {
            ParkingData.getSlotList().add(
                    new ParkingSlot(String.format("C-%02d", i), "C구역")
            );
        }
    }
}

