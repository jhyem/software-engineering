package com.parking.service;

import com.parking.data.ParkingData;
import com.parking.model.ParkingRecord;
import com.parking.model.ParkingSlot;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

public class ParkingService {

    private static final Pattern VEHICLE_NUMBER = Pattern.compile("[0-9]{2,3}[가-힣][0-9]{4}");

    private final ParkingSlotService parkingSlotService = new ParkingSlotService();

    public ParkingRecord enterVehicle(String vehicleNumber) {
        String carNumber = normalizeVehicleNumber(vehicleNumber);
        if (carNumber == null || !VEHICLE_NUMBER.matcher(carNumber).matches()) {
            throw new IllegalArgumentException("차량 번호를 12가3456 또는 123가4567 형식으로 입력하세요.");
        }
        if (findActiveRecord(carNumber) != null) {
            throw new IllegalStateException("이미 주차 중인 차량입니다.");
        }

        String recordId = nextRecordId();
        LocalDateTime entryTime = LocalDateTime.now();
        ParkingSlot slot = parkingSlotService.allocateSlot(carNumber);
        if (slot == null) {
            throw new IllegalStateException("빈 주차 공간이 없습니다.");
        }

        ParkingRecord record = new ParkingRecord(recordId, carNumber, slot.getSlotId(), entryTime);
        ParkingData.getRecordList().add(record);
        return record;
    }

    public boolean exitVehicle(String vehicleNumber) {
        ParkingRecord record = findActiveRecord(vehicleNumber);
        if (record == null || !record.isPaid()) {
            return false;
        }

        LocalDateTime exitTime = LocalDateTime.now();
        parkingSlotService.releaseSlot(record.getSlotId());
        record.setExitTime(exitTime);
        return true;
    }

    public ParkingRecord findActiveRecord(String vehicleNumber) {
        String carNumber = normalizeVehicleNumber(vehicleNumber);
        if (carNumber == null || carNumber.isEmpty()) {
            return null;
        }

        for (ParkingRecord record : ParkingData.getRecordList()) {
            if (record.getExitTime() == null
                    && carNumber.equals(normalizeVehicleNumber(record.getCarNumber()))) {
                return record;
            }
        }

        return null;
    }

    private String nextRecordId() {
        Set<String> existingIds = new HashSet<>();
        for (ParkingRecord record : ParkingData.getRecordList()) {
            existingIds.add(record.getRecordId());
        }

        for (int sequence = 1; ; sequence++) {
            String recordId = String.format(Locale.ROOT, "R%03d", sequence);
            if (!existingIds.contains(recordId)) {
                return recordId;
            }
        }
    }

    private String normalizeVehicleNumber(String vehicleNumber) {
        return vehicleNumber == null ? null : vehicleNumber.replaceAll("\\s+", "");
    }
}
