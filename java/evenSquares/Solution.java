package evenSquares;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Numbers n = new Numbers();

        check(n.evenSquares(List.of(1, 2, 3, 4, 5, 6)), List.of(4, 16, 36));
        check(n.evenSquares(List.of(1, 3)), List.of());
        check(n.evenSquares(List.of()), List.of());
        check(n.evenSquares(List.of(0)), List.of(0));
        check(n.evenSquares(List.of(2)), List.of(4));
        check(n.evenSquares(List.of(-2, -3, -4)), List.of(4, 16));
        check(n.evenSquares(List.of(2, 2, 4)), List.of(4, 4, 16));
        check(n.evenSquares(List.of(6, 4, 2)), List.of(36, 16, 4));
        check(n.evenSquares(List.of(46340, 46341)), List.of(2147395600));

        List<Integer> input = new ArrayList<>();
        List<Integer> expectedBig = new ArrayList<>();
        for (int i = 0; i <= 46340; i++) {
            input.add(i);
            if (i % 2 == 0)
                expectedBig.add(i * i);
        }
        check(n.evenSquares(input), expectedBig);
    }

    static void check(List<Integer> result, List<Integer> expected) {
        boolean ok = result.equals(expected);
        System.out.println((ok ? "OK " : "KO ")
                + (ok && result.size() > 20 ? "taille=" + result.size()
                        : "Result=" + result + " Expected=" + expected));
    }
}

class Numbers {
    List<Integer> evenSquares(List<Integer> list) {
        List<Integer> newList = new ArrayList<>(list).stream()
                .filter(item -> item % 2 == 0)
                .map(item -> item * item).toList();
        return newList;
    }
}