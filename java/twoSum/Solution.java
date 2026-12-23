
import java.io.*;
import java.util.*;

class Solution {
    public static void main(String[] args) {
        Pairs p = new Pairs();

        check(p.twoSum(new int[] { 2, 7, 11, 15 }, 9), new int[] { 0, 1 });
        check(p.twoSum(new int[] { 3, 2, 4 }, 6), new int[] { 1, 2 });
        check(p.twoSum(new int[] { 3, 3 }, 6), new int[] { 0, 1 });
        check(p.twoSum(new int[] { 1, 2 }, 3), new int[] { 0, 1 });
        check(p.twoSum(new int[] { 1, 2, 3, 4, 5, 6 }, 11), new int[] { 4, 5 });
        check(p.twoSum(new int[] { -1, -2, -3, -4, -5 }, -8), new int[] { 2, 4 });
        check(p.twoSum(new int[] { -3, 4, 3, 90 }, 0), new int[] { 0, 2 });
        check(p.twoSum(new int[] { 0, 4, 3, 0 }, 0), new int[] { 0, 3 });
        check(p.twoSum(new int[] { 1, 5, 5, 3 }, 10), new int[] { 1, 2 });
        check(p.twoSum(new int[] { 1000000000, 1000000000, 5 }, 2000000000), new int[] { 0, 1 });
    }

    static void check(int[] result, int[] expected) {
        System.out.println((Arrays.equals(result, expected) ? "OK " : "KO ")
                + "Result=" + Arrays.toString(result)
                + " Expected=" + Arrays.toString(expected));
    }
}

class Pairs {

    int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        boolean hasFind = false;

        int numId = 0;
        int n2Id = 0;
        for (int i = 0; i < nums.length; i++) {
            if (hasFind)
                break;
            int num = nums[i];
            for (int i2 = 0; i2 < nums.length; i2++) {
                int n2 = nums[i2];
                if (hasFind)
                    break;

                if (numId == n2Id) {
                    n2Id++;
                    continue;
                }
                if (num + n2 == target) {
                    result[0] = numId;
                    result[1] = n2Id;
                    hasFind = true;
                }

                n2Id++;
            }
            n2Id = 0;
            numId++;
        }

        return hasFind ? result : new int[0];
    }

}