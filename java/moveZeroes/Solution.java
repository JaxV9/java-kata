package moveZeroes;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        ArrayUtils u = new ArrayUtils();

        check(u.moveZeroes(new int[] { 0, 1, 0, 3, 12 }), new int[] { 1, 3, 12, 0, 0 });
        check(u.moveZeroes(new int[] { 0 }), new int[] { 0 });
        check(u.moveZeroes(new int[] {}), new int[] {});
        check(u.moveZeroes(new int[] { 1 }), new int[] { 1 });
        check(u.moveZeroes(new int[] { 1, 2, 3 }), new int[] { 1, 2, 3 });
        check(u.moveZeroes(new int[] { 0, 0, 0 }), new int[] { 0, 0, 0 });
        check(u.moveZeroes(new int[] { 0, 0, 1 }), new int[] { 1, 0, 0 });
        check(u.moveZeroes(new int[] { 1, 0 }), new int[] { 1, 0 });
        check(u.moveZeroes(new int[] { 0, 1 }), new int[] { 1, 0 });
        check(u.moveZeroes(new int[] { 1, 2, 0, 0 }), new int[] { 1, 2, 0, 0 });
        check(u.moveZeroes(new int[] { 3, 0, 1, 0, 2 }), new int[] { 3, 1, 2, 0, 0 });
        check(u.moveZeroes(new int[] { -1, 0, -2, 0, 3 }), new int[] { -1, -2, 3, 0, 0 });

        int[] big = new int[100000];
        int[] expectedBig = new int[100000];
        int pos = 0;
        for (int i = 0; i < big.length; i++) {
            if (i % 2 == 0)
                big[i] = 0;
            else {
                big[i] = i;
                expectedBig[pos++] = i;
            }
        }
        check(u.moveZeroes(big), expectedBig);
    }

    static void check(int[] result, int[] expected) {
        boolean ok = Arrays.equals(result, expected);
        System.out.println((ok ? "OK " : "KO ")
                + (expected.length > 20 ? "longueur=" + result.length
                        : "Result=" + Arrays.toString(result)
                                + " Expected=" + Arrays.toString(expected)));
    }
}

class ArrayUtils {
    int[] moveZeroes(int[] nums) {
        List<Integer> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        for (int num : nums) {
            if (num == 0) {
                temp.add(0);
            } else {
                result.add(num);
            }
        }
        result.addAll(temp);
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}