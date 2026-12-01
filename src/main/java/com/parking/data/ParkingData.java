package com.parking.data;

import com.parking.model.ParkingSlot;
import com.parking.model.ParkingRecord;
import com.parking.model.Payment;

import java.util.ArrayList;
import java.util.List;

public class ParkingData {

    // 주차 공간 목록
    private static final List<ParkingSlot> slotList = new ArrayList<>();

    // 주차 기록 목록
    private static final List<ParkingRecord> recordList = new ArrayList<>();

    // 결제 기록 목록
    private static final List<Payment> paymentList = new ArrayList<>();

    // Getter
    public static List<ParkingSlot> getSlotList() {
        return slotList;
    }

    public static List<ParkingRecord> getRecordList() {
        return recordList;
    }

    public static List<Payment> getPaymentList() {
        return paymentList;
    }
}
