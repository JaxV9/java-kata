package paymentMethod;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        List<PaymentMethod> methods = List.of(new Card(), new PayPal(), new BankTransfer());

        for (int amount : new int[] { 3000, 8000, 20000 }) {
            PaymentMethod best = cheapest(methods, amount);
            System.out.println(amount + " -> " + best.label() + " (" + best.fee(amount) + ")");
        }
    }

    public static PaymentMethod cheapest(List<PaymentMethod> methods, int amount) {
        PaymentMethod cheapestOne = null;

        for (PaymentMethod method : methods) {
            if (cheapestOne == null) {
                cheapestOne = method;
            } else if (cheapestOne.fee(amount) > method.fee(amount)) {
                cheapestOne = method;
            }

        }
        return cheapestOne;
    }

}