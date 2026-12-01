package com.parking.model;

import java.time.LocalDateTime;

public class Payment {

    private String paymentId;              // 결제 ID
    private String recordId;               // 주차 기록 ID
    private String carNumber;              // 차량 번호
    private int amount;                    // 결제 금액
    private String paymentMethod;           // 결제 수단
    private LocalDateTime paymentTime;     // 결제 시간

    // 생성자
    public Payment(String paymentId, String recordId, String carNumber,
                   int amount, String paymentMethod, LocalDateTime paymentTime) {
        this.paymentId = paymentId;
        this.recordId = recordId;
        this.carNumber = carNumber;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentTime = paymentTime;
    }

    // Getter
    public String getPaymentId() {
        return paymentId;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public int getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }

    // Setter
    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setPaymentTime(LocalDateTime paymentTime) {
        this.paymentTime = paymentTime;
    }
}