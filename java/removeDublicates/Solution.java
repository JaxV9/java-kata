package removeDublicates;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Cleaner c = new Cleaner();

        run(c, new int[] { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 }, 5, new int[] { 0, 1, 2, 3, 4 });
        run(c, new int[] { 1, 1 }, 1, new int[] { 1 });
        run(c, new int[] {}, 0, new int[] {});
        run(c, new int[] { 1 }, 1, new int[] { 1 });
        run(c, new int[] { 1, 2, 3 }, 3, new int[] { 1, 2, 3 });
        run(c, new int[] { 2, 2, 2, 2 }, 1, new int[] { 2 });
        run(c, new int[] { 1, 1, 2 }, 2, new int[] { 1, 2 });
        run(c, new int[] { 1, 2, 2 }, 2, new int[] { 1, 2 });
        run(c, new int[] { 0, 0, 0, 1 }, 2, new int[] { 0, 1 });
        run(c, new int[] { -3, -3, 0, 0, 5 }, 3, new int[] { -3, 0, 5 });

        int[] big = new int[100000];
        int[] expectedBig = new int[50000];
        for (int i = 0; i < big.length; i++)
            big[i] = i / 2;
        for (int i = 0; i < expectedBig.length; i++)
            expectedBig[i] = i;
        run(c, big, 50000, expectedBig);
    }

    static void run(Cleaner c, int[] input, int expectedK, int[] expectedPrefix) {
        int k = c.removeDuplicates(input);
        boolean ok = k == expectedK
                && k >= 0 && k <= input.length
                && Arrays.equals(Arrays.copyOf(input, k), expectedPrefix);
        System.out.println((ok ? "OK " : "KO ")
                + (expectedPrefix.length > 20 ? "k=" + k
                        : "k=" + k + " début=" + Arrays.toString(
                                Arrays.copyOf(input, Math.max(0, Math.min(k, input.length))))
                                + " attendu k=" + expectedK + " " + Arrays.toString(expectedPrefix)));
    }
}

class Cleaner {

    int removeDuplicates(int[] sortedNums) {
        int left = 0;
        int right = 1;
        int count = 1;

        if (sortedNums.length == 0)
            return 0;

        while (right < sortedNums.length) {
            int currentNumber = sortedNums[left];
            int currentComparison = sortedNums[right];

            if (currentNumber == currentComparison) {
                right++;
                continue;
            } else {
                left++;
                sortedNums[left] = currentComparison;
                count = count + 1;
                right++;
            }
        }
        return count;
    }

}