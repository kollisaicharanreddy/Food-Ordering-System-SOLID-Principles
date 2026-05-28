package payment;

import dto.Payment;
import enums.PaymentStatus;

public class CardPayment
        implements PaymentStrategy {

    @Override
    public Payment pay(double amount) {

        System.out.println("Card Payment Successful");

        return new Payment( amount, PaymentStatus.SUCCESS);
    }
}