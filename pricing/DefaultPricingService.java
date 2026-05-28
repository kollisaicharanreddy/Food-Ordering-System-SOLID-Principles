package pricing;

import dto.Cart;
import dto.CartItem;

public class DefaultPricingService implements PricingService {

    @Override
    public double calculateTotal(Cart cart) {

        double total = 0;

        for (CartItem item : cart.getItems()) {

            total += item.getTotalPrice();
        }

        double tax = total * 0.05;
        double deliveryFee = 40;

        return total + tax + deliveryFee;
    }
}