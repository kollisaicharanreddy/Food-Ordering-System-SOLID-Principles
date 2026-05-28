package dto;

import enums.PaymentStatus;

public class Payment {

    private double amount;
    private PaymentStatus status;

    public Payment(double amount, PaymentStatus status) {

        this.amount = amount;
        this.status = status;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }
}