package intersect;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Sets s = new Sets();

        check(s.intersect(new int[] { 1, 2, 2, 1 }, new int[] { 2, 2 }), List.of(2));
        check(s.intersect(new int[] { 4, 9, 5 }, new int[] { 9, 4, 9, 8, 4 }), List.of(4, 9));
        check(s.intersect(new int[] { 1, 2 }, new int[] { 3, 4 }), List.of());
        check(s.intersect(new int[] {}, new int[] {}), List.of());
        check(s.intersect(new int[] {}, new int[] { 1, 2 }), List.of());
        check(s.intersect(new int[] { 1, 2 }, new int[] {}), List.of());
        check(s.intersect(new int[] { 7 }, new int[] { 7 }), List.of(7));
        check(s.intersect(new int[] { 1, 2, 3 }, new int[] { 1, 2, 3 }), List.of(1, 2, 3));
        check(s.intersect(new int[] { 5, 3, 1 }, new int[] { 1, 3, 5 }), List.of(1, 3, 5));
        check(s.intersect(new int[] { -1, -2, 0 }, new int[] { 0, -2, 5 }), List.of(-2, 0));
        check(s.intersect(new int[] { 2, 2, 2 }, new int[] { 2, 2 }), List.of(2));
        check(s.intersect(new int[] { 1, 3, 5, 7 }, new int[] { 2, 3, 5, 8 }), List.of(3, 5));

        int[] a = new int[100000];
        int[] b = new int[100000];
        for (int i = 0; i < 100000; i++) {
            a[i] = i;
            b[i] = i + 50000;
        }
        List<Integer> expectedBig = new ArrayList<>();
        for (int i = 50000; i < 100000; i++)
            expectedBig.add(i);
        check(s.intersect(a, b), expectedBig);
    }

    static void check(List<Integer> result, List<Integer> expected) {
        boolean ok = result.equals(expected);
        System.out.println((ok ? "OK " : "KO ")
                + (ok && result.size() > 20 ? "taille=" + result.size()
                        : "Result=" + result + " Expected=" + expected));
    }
}

class Sets {
    List<Integer> intersect(int[] a, int[] b) {
        Set<Integer> intersectNumbers = new HashSet<>();
        List<Integer> aList = Arrays.stream(a).boxed().toList();
        Set<Integer> aSet = new HashSet<>(aList);

        for (int item : b) {
            if (aSet.contains(item)) {
                intersectNumbers.add(item);
            }
        }
        List<Integer> result = new ArrayList<>(intersectNumbers);
        Collections.sort(result);

        return result;
    }
}