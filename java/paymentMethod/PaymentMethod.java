package paymentMethod;

public interface PaymentMethod {
    String label();

    int fee(int amount);
}
