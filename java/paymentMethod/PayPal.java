package paymentMethod;

public class PayPal implements PaymentMethod {
    public String label() {
        return "PayPal";
    }

    public int fee(int amount) {
        int total = (int) ((amount * 1.3) + 35);
        return total - amount;
    }
}