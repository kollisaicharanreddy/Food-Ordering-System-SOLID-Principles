package payment;

import dto.Payment;

public interface PaymentStrategy {

    Payment pay(double amount);
}