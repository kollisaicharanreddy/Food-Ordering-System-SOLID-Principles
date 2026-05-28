package delivery;

import dto.Address;
import dto.DeliveryPartner;
import dto.Order;

public class SimpleDeliveryService implements DeliveryService {

    @Override
    public DeliveryPartner assignPartner(Order order) {

        DeliveryPartner partner =new DeliveryPartner(1, "Ravi", new Address("MG Road", "Bangalore", "Karnataka", "560001"));

        System.out.println("Assigned Delivery Partner: "+ partner.getName());

        return partner;
    }
}