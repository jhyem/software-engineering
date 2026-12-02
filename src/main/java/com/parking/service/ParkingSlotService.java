
package com.parking.service;

import com.parking.data.ParkingData;
import com.parking.model.ParkingSlot;

public class ParkingSlotService {

    // 빈 공간이 없으면 null을 반환한다.
    public ParkingSlot findAvailableSlot() {
        for (ParkingSlot slot : ParkingData.getSlotList()) {
            if (!slot.isOccupied()) {
                return slot;
            }
        }

        return null;
    }

    public int getAvailableCount() {
        int count = 0;
        for (ParkingSlot slot : ParkingData.getSlotList()) {
            if (!slot.isOccupied()) {
                count++;
            }
        }

        return count;
    }

    public int getTotalCount() {
        return ParkingData.getSlotList().size();
    }

    // 차량 번호 검증과 중복 입차 확인은 입차 서비스에서 수행한다.
    public ParkingSlot allocateSlot(String vehicleNumber) {
        if (vehicleNumber == null || vehicleNumber.isBlank()) {
            throw new IllegalArgumentException("차량 번호를 입력하세요.");
        }

        ParkingSlot slot = findAvailableSlot();
        if (slot == null) {
            return null;
        }

        slot.setCarNumber(vehicleNumber);
        slot.setOccupied(true);
        return slot;
    }

    // 등록되지 않은 주차 공간 번호는 예외로 처리한다.
    public void releaseSlot(String slotId) {
        for (ParkingSlot slot : ParkingData.getSlotList()) {
            if (slot.getSlotId().equals(slotId)) {
                slot.setOccupied(false);
                slot.setCarNumber(null);
                return;
            }
        }

        throw new IllegalArgumentException("등록되지 않은 주차 공간입니다: " + slotId);
    }
}
