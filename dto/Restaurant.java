package dto;

import java.util.List;

public class Restaurant {

    private int id;
    private String name;
    private Address address;
    private List<MenuItem> menu;

    public Restaurant( int id, String name, Address address, List<MenuItem> menu) {

        this.id = id;
        this.name = name;
        this.address = address;
        this.menu = menu;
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

    public List<MenuItem> getMenu() {
        return menu;
    }
}