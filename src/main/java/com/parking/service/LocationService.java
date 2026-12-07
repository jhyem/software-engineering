package com.parking.service;

import com.parking.data.ParkingData;
import com.parking.model.ParkingRecord;
import com.parking.model.ParkingSlot;

public class LocationService {

    private final ParkingService parkingService = new ParkingService();

    public String findVehicleLocation(String carNumber) {
        ParkingRecord record = parkingService.findActiveRecord(carNumber);
        if (record != null) {
            for (ParkingSlot slot : ParkingData.getSlotList()) {
                if (slot.getSlotId().equals(record.getSlotId())
                        && slot.isOccupied()
                        && record.getCarNumber().equals(slot.getCarNumber())) {
                    return slot.getZone() + " " + slot.getSlotId();
                }
            }
        }

        return "주차 중인 차량을 찾을 수 없습니다.";
    }
}
