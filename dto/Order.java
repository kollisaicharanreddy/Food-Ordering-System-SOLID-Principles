package dto;

import enums.OrderStatus;

public class Order {

    private int id;
    private Customer customer;
    private Restaurant restaurant;
    private Cart cart;
    private Address deliveryAddress;
    private OrderStatus status;

    public Order(int id, Customer customer, Restaurant restaurant, Cart cart, Address deliveryAddress) {

        this.id = id;
        this.customer = customer;
        this.restaurant = restaurant;
        this.cart = cart;
        this.deliveryAddress = deliveryAddress;
        this.status = OrderStatus.CREATED;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public Cart getCart() {
        return cart;
    }

    public Address getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public OrderStatus getStatus() {
        return status;
    }
}