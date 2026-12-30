package carRental;

public abstract class Vehicle {
    protected final String name;
    protected final int price;

    public Vehicle(String name, int price) {
        this.name = name;
        this.price = price;
    }

    int rentalPrice(int days) {
        return this.price * days;
    }

    String getName() {
        return this.name;
    }
}