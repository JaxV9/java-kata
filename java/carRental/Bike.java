package carRental;

public class Bike extends Vehicle {
    protected static final int PRICE = 15;

    public Bike(String name) {
        super(name, PRICE);
    }

    @Override
    int rentalPrice(int days) {
        int price = PRICE * days;
        if (days >= 7) {
            return price - 15;
        }
        return this.price * days;
    }
}
