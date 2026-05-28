package payment;

import dto.Payment;
import enums.PaymentStatus;

public class WalletPayment
        implements PaymentStrategy {

    @Override
    public Payment pay(double amount) {

        System.out.println( "Wallet Payment Successful");

        return new Payment(amount, PaymentStatus.SUCCESS);
    }
}