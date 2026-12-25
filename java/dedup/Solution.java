import java.io.*;
import java.util.*;

class Solution {
    public static void main(String[] args) {
        Dedup d = new Dedup();

        check(d.dedupe(List.of(3, 1, 3, 2, 1)), List.of(3, 1, 2));
        check(d.dedupe(List.of()), List.of());
        check(d.dedupe(List.of(1)), List.of(1));
        check(d.dedupe(List.of(1, 1, 1)), List.of(1));
        check(d.dedupe(List.of(1, 2, 3)), List.of(1, 2, 3));
        check(d.dedupe(List.of(5, 4, 5, 4, 3)), List.of(5, 4, 3));
        check(d.dedupe(List.of(-1, 0, -1, 0)), List.of(-1, 0));
        check(d.dedupe(List.of(1000, 1000, 2000, 1000)), List.of(1000, 2000));

        List<Integer> big = new ArrayList<>();
        List<Integer> expectedBig = new ArrayList<>();
        for (int i = 0; i < 100000; i++)
            big.add(i % 1000);
        for (int i = 0; i < 1000; i++)
            expectedBig.add(i);
        check(d.dedupe(big), expectedBig);
    }

    static void check(List<Integer> result, List<Integer> expected) {
        boolean ok = result.equals(expected);
        System.out.println((ok ? "OK " : "KO ")
                + (ok && result.size() > 20 ? "taille=" + result.size()
                        : "Result=" + result + " Expected=" + expected));
    }
}

class Dedup {

    List<Integer> dedupe(List<Integer> list) {
        Set<Integer> result = new LinkedHashSet<>();
        for (int item : list) {
            result.add(item);
        }
        return new ArrayList<>(List.copyOf(result));
    }
}