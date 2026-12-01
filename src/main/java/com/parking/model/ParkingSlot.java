
package com.parking.model;

public class ParkingSlot {

    private String slotId;       // 주차 공간 번호
    private String zone;         // 주차 구역
    private boolean isOccupied;  // 주차 여부
    private String carNumber;    // 주차된 차량 번호

    // 생성자
    public ParkingSlot(String slotId, String zone) {
        this.slotId = slotId;
        this.zone = zone;
        this.isOccupied = false;
        this.carNumber = null;
    }

    // Getter
    public String getSlotId() {
        return slotId;
    }

    public String getZone() {
        return zone;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public String getCarNumber() {
        return carNumber;
    }

    // Setter
    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public void setOccupied(boolean occupied) {
        this.isOccupied = occupied;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }
}
