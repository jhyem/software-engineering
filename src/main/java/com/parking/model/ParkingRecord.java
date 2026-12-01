
package com.parking.model;

import java.time.LocalDateTime;

public class ParkingRecord {

    private String recordId;             // 주차 기록 ID
    private String carNumber;            // 차량 번호
    private String slotId;               // 주차 공간 번호
    private LocalDateTime entryTime;     // 입차 시간
    private LocalDateTime exitTime;      // 출차 시간
    private boolean isPaid;              // 결제 여부
    private int totalFee;                // 최종 주차 요금

    // 생성자 (입차 시 기록 생성)
    public ParkingRecord(String recordId, String carNumber, String slotId,
                         LocalDateTime entryTime) {
        this.recordId = recordId;
        this.carNumber = carNumber;
        this.slotId = slotId;
        this.entryTime = entryTime;
        this.exitTime = null;
        this.isPaid = false;
        this.totalFee = 0;
    }

    // Getter
    public String getRecordId() {
        return recordId;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public String getSlotId() {
        return slotId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public int getTotalFee() {
        return totalFee;
    }

    // Setter
    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public void setPaid(boolean paid) {
        this.isPaid = paid;
    }

    public void setTotalFee(int totalFee) {
        this.totalFee = totalFee;
    }
}
