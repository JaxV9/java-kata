package reverser;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Reverser r = new Reverser();

        run(r, new int[] { 1, 2, 3, 4, 5 }, new int[] { 5, 4, 3, 2, 1 });
        run(r, new int[] {}, new int[] {});
        run(r, new int[] { 1 }, new int[] { 1 });
        run(r, new int[] { 1, 2 }, new int[] { 2, 1 });
        run(r, new int[] { 1, 2, 3 }, new int[] { 3, 2, 1 });
        run(r, new int[] { 1, 2, 3, 4 }, new int[] { 4, 3, 2, 1 });
        run(r, new int[] { 1, 1, 2, 2 }, new int[] { 2, 2, 1, 1 });
        run(r, new int[] { 1, 2, 1 }, new int[] { 1, 2, 1 });
        run(r, new int[] { -3, 0, 7, -1 }, new int[] { -1, 7, 0, -3 });

        int[] big = new int[100001];
        int[] expectedBig = new int[100001];
        for (int i = 0; i < big.length; i++) {
            big[i] = i;
            expectedBig[i] = 100000 - i;
        }
        run(r, big, expectedBig);
    }

    static void run(Reverser r, int[] input, int[] expected) {
        r.reverseInPlace(input);
        boolean ok = Arrays.equals(input, expected);
        System.out.println((ok ? "OK " : "KO ")
                + (expected.length > 20 ? "longueur=" + input.length
                        : "Result=" + Arrays.toString(input)
                                + " Expected=" + Arrays.toString(expected)));
    }
}

class Reverser {

    void reverseInPlace(int[] a) {
        int left = 0;
        int right = a.length - 1;

        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }

}