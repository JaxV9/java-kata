package paymentMethod;

public class Card implements PaymentMethod {

    public String label() {
        return "Card";
    }

    public int fee(int amount) {
        return amount * 2 / 100;
    }
}
