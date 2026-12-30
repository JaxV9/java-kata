package paymentMethod;

public class BankTransfer implements PaymentMethod {
    public String label() {
        return "Virement";
    }

    public int fee(int amount) {
        if (amount >= 10000) {
            return 0;
        } else {
            return 100;
        }
    }
}
