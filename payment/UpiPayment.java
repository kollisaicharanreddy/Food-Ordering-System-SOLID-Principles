package payment;

import dto.Payment;
import enums.PaymentStatus;

public class UpiPayment
        implements PaymentStrategy {

    @Override
    public Payment pay(double amount) {

        System.out.println(  "UPI Payment Successful");

        return new Payment(amount, PaymentStatus.SUCCESS);
    }
}