package carRental;

public class Truck extends Vehicle {
    protected static final int PRICE = 70;

    public Truck(String name) {
        super(name, PRICE);
    }

    @Override
    int rentalPrice(int days) {
        return (PRICE * days) + 100;
    }
}