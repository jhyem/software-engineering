package com.parking.service;

import com.parking.model.ParkingRecord;

import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingFeeService {

    private static final int BASIC_TIME = 30;
    private static final int BASIC_FEE = 1000;
    private static final int ADDITIONAL_TIME = 10;
    private static final int ADDITIONAL_FEE = 500;
    private static final int MAX_FEE = 20000;

    // 주차 요금 계산
    public int calculateFee(ParkingRecord record) {

        if (record == null || record.getEntryTime() == null) {
            throw new IllegalArgumentException("주차 기록이 올바르지 않습니다.");
        }

        // 출차 시간이 있으면 출차 시간, 없으면 현재 시간 기준
        LocalDateTime endTime = record.getExitTime() != null
                ? record.getExitTime()
                : LocalDateTime.now();

        long parkingSeconds = Duration.between(
                record.getEntryTime(), endTime
        ).getSeconds();

        if (parkingSeconds < 0) {
            throw new IllegalArgumentException("출차 시간이 입차 시간보다 빠릅니다.");
        }

        // 기본 요금
        int fee = BASIC_FEE;

        // 최초 30분 초과 시 추가 요금 계산
        long basicSeconds = BASIC_TIME * 60L;

        if (parkingSeconds > basicSeconds) {
            long extraSeconds = parkingSeconds - basicSeconds;
            long unitSeconds = ADDITIONAL_TIME * 60L;

            long extraUnits = (extraSeconds + unitSeconds - 1)
                    / unitSeconds;

            long calculatedFee = BASIC_FEE
                    + extraUnits * ADDITIONAL_FEE;

            fee = (int) Math.min(calculatedFee, MAX_FEE);
        }

        return fee;
    }
}

