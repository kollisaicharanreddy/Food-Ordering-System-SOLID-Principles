import delivery.DeliveryService;
import delivery.SimpleDeliveryService;
import dto.*;
import notification.*;
import payment.*;
import pricing.DefaultPricingService;
import pricing.PricingService;
import service.OrderService;
import tracking.TrackingService;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Address customerAddress = new Address( "Street 1", "Hyderabad", "Telangana", "500001");
        Address restaurantAddress = new Address( "Food Street", "Hyderabad", "Telangana", "500002");

        MenuItem pizza = new MenuItem(1, "Pizza", 250);
        MenuItem burger = new MenuItem( 2, "Burger", 120 );

        Restaurant restaurant = new Restaurant( 1, "Pizza Hut", restaurantAddress, Arrays.asList(pizza, burger));

        CartItem item1 = new CartItem(pizza, 2);
        CartItem item2 = new CartItem(burger, 1);
        Cart cart = new Cart(Arrays.asList( item1, item2));

        Customer customer =new Customer(1, "Sai", "sai@gmail.com", customerAddress);

        PricingService pricingService =new DefaultPricingService();
        pricing.DiscountService discountService = new pricing.DefaultDiscountService();

        DeliveryService deliveryService = new SimpleDeliveryService();
        List<NotificationService> notifications = Arrays.asList( new EmailNotification(), new SmsNotification(), new PushNotification());

        OrderService orderService = new OrderService( pricingService, discountService, deliveryService, notifications);
        PaymentStrategy paymentStrategy = new UpiPayment();
        Order order = orderService.placeOrder( 101, customer,restaurant, cart, customerAddress, paymentStrategy, null, 0);

        TrackingService trackingService = new TrackingService();
        trackingService.track(order);
    }
}