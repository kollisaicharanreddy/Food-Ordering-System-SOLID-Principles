package payment;

import dto.Payment;
import enums.PaymentStatus;

public class CashPayment
        implements PaymentStrategy {

    @Override
    public Payment pay(double amount) {

        System.out.println( "Cash On Delivery Selected");

        return new Payment(amount, PaymentStatus.SUCCESS);
    }
}