package delivery;

import dto.DeliveryPartner;
import dto.Order;

public interface DeliveryService {

    DeliveryPartner assignPartner(Order order);
}