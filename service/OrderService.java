package service;

import delivery.DeliveryService;
import dto.*;
import enums.OrderStatus;
import notification.NotificationService;
import payment.PaymentStrategy;
import pricing.DiscountService;
import pricing.PricingService;

import java.util.List;

public class OrderService {

    private PricingService pricingService;
    private DiscountService discountService;
    private DeliveryService deliveryService;
    private List<NotificationService> notifications;

    public OrderService(PricingService pricingService, DiscountService discountService, DeliveryService deliveryService, List<NotificationService> notifications) {

        this.pricingService = pricingService;
        this.discountService = discountService;
        this.deliveryService = deliveryService;
        this.notifications = notifications;
    }

    public Order placeOrder(int orderId, Customer customer, Restaurant restaurant, Cart cart, Address deliveryAddress, PaymentStrategy paymentStrategy, String promoCode, int loyaltyPoints) {

        Order order = new Order(orderId, customer, restaurant, cart, deliveryAddress);
        double total = pricingService.calculateTotal(cart);
        System.out.println( "Original Total: " + total);

        total = discountService.applyPromoCode(total, promoCode);
        total = discountService.applyLoyaltyDiscount(total, loyaltyPoints);

        System.out.println( "Final Amount After Discounts: "+ total);

        Payment payment = paymentStrategy.pay(total);

        if (payment.getStatus().name().equals("SUCCESS")) {
            order.setStatus(OrderStatus.PAYMENT_COMPLETED);
            deliveryService.assignPartner(order);
            notifyUsers("Order placed successfully for " + customer.getName());
        }
        return order;
    }

    private void notifyUsers(String message) {

        for (NotificationService service: notifications) {
            service.send(message);
        }
    }
}