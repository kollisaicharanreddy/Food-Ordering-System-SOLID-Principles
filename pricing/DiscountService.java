package pricing;

public interface DiscountService {

    double applyPromoCode(double totalAmount, String promoCode);

    double applyLoyaltyDiscount(double totalAmount, int loyaltyPoints);
}