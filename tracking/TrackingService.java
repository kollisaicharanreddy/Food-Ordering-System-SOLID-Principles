package tracking;

import dto.Order;

public class TrackingService {

    public void track(Order order) {

        System.out.println("Current Order Status: "+ order.getStatus());
    }
}