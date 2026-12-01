package com.parking.service;

import com.parking.data.ParkingData;
import com.parking.model.ParkingRecord;
import com.parking.model.ParkingSlot;

public class LocationService {

    // 차량 위치 조회
    public String findVehicleLocation(String carNumber) {

        // 현재 주차 기록 검색
        for (ParkingRecord record : ParkingData.getRecordList()) {

            if (record.getCarNumber().equals(carNumber)
                    && record.getExitTime() == null) {

                // 주차면 정보 검색
                for (ParkingSlot slot : ParkingData.getSlotList()) {

                    if (slot.getSlotId().equals(record.getSlotId())
                            && slot.isOccupied()
                            && carNumber.equals(slot.getCarNumber())) {

                        return slot.getZone() + " " + slot.getSlotId();
                    }
                }
            }
        }

        return "주차 중인 차량을 찾을 수 없습니다.";
    }
}

