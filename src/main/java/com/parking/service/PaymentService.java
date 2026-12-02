package com.parking.service;

import com.parking.data.ParkingData;
import com.parking.model.ParkingRecord;
import com.parking.model.Payment;

import java.time.LocalDateTime;

public class PaymentService {

    private final ParkingFeeService feeService = new ParkingFeeService();

    // 차량 번호로 현재 주차 기록 조회
    private ParkingRecord findActiveRecord(String carNumber) {

        for (ParkingRecord record : ParkingData.getRecordList()) {
            if (record.getCarNumber().equals(carNumber)
                    && record.getExitTime() == null) {
                return record;
            }
        }

        return null;
    }

    // 차량 번호로 주차 요금 조회
    public int getParkingFee(String carNumber) {

        if (carNumber == null || carNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("차량 번호를 입력하세요.");
        }

        // 현재 주차 기록 조회
        ParkingRecord record = findActiveRecord(carNumber.trim());

        if (record == null) {
            throw new IllegalArgumentException(
                    "주차 중인 차량을 찾을 수 없습니다."
            );
        }

        if (record.isPaid()) {
            throw new IllegalStateException("이미 결제된 차량입니다.");
        }

        // 주차 요금 계산
        return feeService.calculateFee(record);
    }

    // 차량 번호로 주차 시간 조회
    public String getParkingDuration(String carNumber) {

        if (carNumber == null || carNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("차량 번호를 입력하세요.");
        }

        ParkingRecord record = findActiveRecord(carNumber.trim());

        if (record == null) {
            throw new IllegalArgumentException(
                    "주차 중인 차량을 찾을 수 없습니다."
            );
        }

        LocalDateTime endTime = LocalDateTime.now();

        long minutes = java.time.Duration.between(
                record.getEntryTime(), endTime
        ).toMinutes();

        if (minutes < 0) {
            throw new IllegalArgumentException("주차 기록 시간이 올바르지 않습니다.");
        }

        return minutes + "분";
    }

    // 결제 처리
    public Payment processPayment(String carNumber, String paymentMethod) {

        // 결제 수단 확인
        if (!"현금".equals(paymentMethod)
                && !"카드".equals(paymentMethod)) {
            throw new IllegalArgumentException("올바르지 않은 결제 수단입니다.");
        }

        // 현재 주차 기록 조회
        ParkingRecord record = findActiveRecord(carNumber);

        if (record == null) {
            throw new IllegalArgumentException("주차 중인 차량을 찾을 수 없습니다.");
        }

        // 중복 결제 방지
        if (record.isPaid()) {
            throw new IllegalStateException("이미 결제된 차량입니다.");
        }

        // 주차 요금 계산
        int fee = feeService.calculateFee(record);

        // 결제 내역 생성
        String paymentId = String.format(
                "P%03d", ParkingData.getPaymentList().size() + 1
        );

        Payment payment = new Payment(
                paymentId,
                record.getRecordId(),
                record.getCarNumber(),
                fee,
                paymentMethod,
                LocalDateTime.now()
        );

        // 결제 내역 저장 및 주차 기록 갱신
        ParkingData.getPaymentList().add(payment);

        record.setTotalFee(fee);
        record.setPaid(true);

        return payment;
    }
}
