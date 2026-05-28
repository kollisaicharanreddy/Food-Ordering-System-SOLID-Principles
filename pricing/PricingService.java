package pricing;

import dto.Cart;

public interface PricingService {

    double calculateTotal(Cart cart);
}