package dto;

public class CartItem {

    private MenuItem item;
    private int quantity;

    public CartItem(MenuItem item, int quantity) {

        this.item = item;
        this.quantity = quantity;
    }

    public double getTotalPrice() {

        return item.getPrice() * quantity;
    }

    public MenuItem getItem() {
        return item;
    }
}