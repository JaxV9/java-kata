package duplicates;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Duplicates d = new Duplicates();

        check(d.containsDuplicate(new int[] { 1, 2, 3, 1 }), true);
        check(d.containsDuplicate(new int[] { 1, 2, 3, 4 }), false);
        check(d.containsDuplicate(new int[] {}), false);
        check(d.containsDuplicate(new int[] { 1 }), false);
        check(d.containsDuplicate(new int[] { 1, 1 }), true);
        check(d.containsDuplicate(new int[] { 0, 0 }), true);
        check(d.containsDuplicate(new int[] { -1, -1 }), true);
        check(d.containsDuplicate(new int[] { -1, 1 }), false);
        check(d.containsDuplicate(new int[] { 5, 3, 8, 9, 2, 7, 4, 6, 1, 5 }), true);

        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++)
            big[i] = i;
        check(d.containsDuplicate(big), false);
        big[99999] = 0;
        check(d.containsDuplicate(big), true);
    }

    static void check(boolean result, boolean expected) {
        System.out.println((result == expected ? "OK " : "KO ")
                + "Result=" + result + " Expected=" + expected);
    }
}

class Duplicates {

    boolean containsDuplicate(int[] nums) {
        Map<Integer, Integer> previous = new HashMap<>();
        boolean result = false;

        for (int i = 0; i < nums.length; i++) {
            int currentNum = nums[i];
            if (previous.containsKey(currentNum)) {
                result = true;
            }

            previous.put(currentNum, i);
        }
        return result;
    }

}