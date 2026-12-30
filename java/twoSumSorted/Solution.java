package twoSumSorted;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Pointers p = new Pointers();

        check(p.twoSumSorted(new int[] { 1, 2, 4, 7, 11 }, 15), new int[] { 2, 4 });
        check(p.twoSumSorted(new int[] { 2, 3, 4 }, 6), new int[] { 0, 2 });
        check(p.twoSumSorted(new int[] { 1, 3, 5 }, 10), new int[] {});
        check(p.twoSumSorted(new int[] {}, 5), new int[] {});
        check(p.twoSumSorted(new int[] { 5 }, 10), new int[] {});
        check(p.twoSumSorted(new int[] { 1, 2 }, 3), new int[] { 0, 1 });
        check(p.twoSumSorted(new int[] { 1, 2 }, 4), new int[] {});
        check(p.twoSumSorted(new int[] { 1, 1 }, 2), new int[] { 0, 1 });
        check(p.twoSumSorted(new int[] { 1, 2, 3, 4, 5, 6 }, 11), new int[] { 4, 5 });
        check(p.twoSumSorted(new int[] { -4, -1, 0, 3, 10 }, 2), new int[] { 1, 3 });
        check(p.twoSumSorted(new int[] { -2, 0, 1, 2 }, 0), new int[] { 0, 3 });
        check(p.twoSumSorted(new int[] { 2, 4, 6 }, 4), new int[] {});

        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++)
            big[i] = i;
        check(p.twoSumSorted(big, 199997), new int[] { 99998, 99999 });
        check(p.twoSumSorted(big, 1), new int[] { 0, 1 });
        check(p.twoSumSorted(big, 200000), new int[] {});
    }

    static void check(int[] result, int[] expected) {
        boolean ok = Arrays.equals(result, expected);
        System.out.println((ok ? "OK " : "KO ")
                + "Result=" + Arrays.toString(result)
                + " Expected=" + Arrays.toString(expected));
    }
}

class Pointers {

    int[] twoSumSorted(int[] sorted, int target) {
        if (sorted.length == 0)
            return new int[0];
        int[] result = new int[2];
        int left = 0;
        int right = sorted.length - 1;

        while (left < right) {
            int currentNumber = sorted[left];
            int currentComparison = sorted[right];
            int total = currentNumber + currentComparison;

            if (total > target) {
                right--;
            } else if (total < target) {
                left++;
            } else {
                result[0] = left;
                result[1] = right;
                return result;
            }
        }

        return new int[0];
    }

}