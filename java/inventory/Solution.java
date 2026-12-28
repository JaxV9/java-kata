import java.io.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class Solution {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.add("pomme", 5);
        inv.add("poire", 3);
        inv.add("pomme", 2);
        check(inv.getQuantity("pomme"), 7, "pomme après 2 ajouts");
        check(inv.remove("poire", 5), false, "retrait trop grand");
        check(inv.getQuantity("poire"), 3, "stock inchangé après échec");
        check(inv.remove("poire", 3), true, "retrait exact");
        check(inv.getQuantity("poire"), 0, "poire épuisée");
        check(inv.total(), 7, "total");

        Inventory empty = new Inventory();
        check(empty.total(), 0, "total vide");
        check(empty.getQuantity("kiwi"), 0, "article inconnu");
        check(empty.remove("kiwi", 1), false, "retrait d'un article inconnu");

        Inventory a = new Inventory();
        a.add("x", 10);
        check(a.remove("x", 4), true, "retrait partiel");
        check(a.getQuantity("x"), 6, "reste après retrait partiel");
        check(a.remove("x", 7), false, "retrait de 7 sur 6");
        check(a.remove("x", 6), true, "retrait du reste");
        check(a.total(), 0, "total après tout retiré");
        a.add("x", 2);
        check(a.getQuantity("x"), 2, "réajout après épuisement");

        Inventory b = new Inventory();
        b.add("a", 1);
        b.add("b", 2);
        b.add("c", 3);
        check(b.total(), 6, "total de 3 articles");
        b.remove("b", 2);
        check(b.total(), 4, "total après retrait");

        Inventory big = new Inventory();
        for (int i = 0; i < 100000; i++)
            big.add("item" + i, 1);
        check(big.total(), 100000, "100000 articles différents");
        Inventory same = new Inventory();
        for (int i = 0; i < 100000; i++)
            same.add("x", 2);
        check(same.getQuantity("x"), 200000, "100000 ajouts du même article");
        check(same.total(), 200000, "total du même article");
    }

    static void check(Object result, Object expected, String label) {
        System.out.println((result.equals(expected) ? "OK " : "KO ")
                + label + " : Result=" + result + " Expected=" + expected);
    }
}

class Inventory {

    private final Map<String, Integer> inventory = new HashMap<>();

    void add(String item, int qty) {
        if (qty == 0)
            return;
        int total = inventory.get(item) == null ? qty : inventory.get(item) + qty;
        inventory.put(item, total);
    }

    int getQuantity(String item) {
        return inventory.get(item) == null ? 0 : inventory.get(item);
    }

    boolean remove(String item, int qty) {
        int currentQuantity = inventory.get(item) == null ? 0 : inventory.get(item);
        if (qty > currentQuantity) {
            return false;
        }
        System.out.println("qty: " + String.valueOf(qty));
        System.out.println("currentQuantity: " + String.valueOf(currentQuantity));
        inventory.put(item, currentQuantity - qty);
        return true;
    }

    int total() {
        int result = 0;
        for (int value : inventory.values()) {
            result = result + value;
        }
        return result;
    }
}