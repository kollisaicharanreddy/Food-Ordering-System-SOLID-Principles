package pricing;

public class DefaultDiscountService implements DiscountService {

    @Override
    public double applyPromoCode(double totalAmount, String promoCode) {

        if (promoCode == null) {
            return totalAmount;
        }

        if (promoCode.equals("FLAT100")) {
            System.out.println( "Promo Code Applied: FLAT100");
            return totalAmount - 100;
        }

        return totalAmount;
    }

    @Override
    public double applyLoyaltyDiscount(double totalAmount, int loyaltyPoints) {

        if (loyaltyPoints >= 100) {

            System.out.println( "Loyalty Discount Applied");
            return totalAmount * 0.90;
        }

        return totalAmount;
    }
}