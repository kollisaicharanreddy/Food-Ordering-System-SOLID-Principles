package dto;

public class Customer {

    private int id;
    private String name;
    private String email;
    private Address address;

    public Customer(int id, String name, String email, Address address) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Address getAddress() {
        return address;
    }
}