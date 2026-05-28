package dto;

public class DeliveryPartner {

    private int id;
    private String name;
    private Address address;

    public DeliveryPartner(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }
}