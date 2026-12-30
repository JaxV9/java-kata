package uniqueChar;

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        UniqueChar uc = new UniqueChar();

        check(uc.firstUniqueIndex("leetcode"), 0);
        check(uc.firstUniqueIndex("loveleetcode"), 2);
        check(uc.firstUniqueIndex("aabb"), -1);
        check(uc.firstUniqueIndex(""), -1);
        check(uc.firstUniqueIndex("z"), 0);
        check(uc.firstUniqueIndex("aabbc"), 4);
        check(uc.firstUniqueIndex("abcabc"), -1);
        check(uc.firstUniqueIndex("aabbcd"), 4);
        check(uc.firstUniqueIndex("Aa"), 0);
        check(uc.firstUniqueIndex("dddccdbba"), 8);
    }

    static void check(int result, int expected) {
        System.out.println((result == expected ? "OK " : "KO ")
                + "Result=" + result + " Expected=" + expected);
    }
}

class UniqueChar {

    int firstUniqueIndex(String s) {
        int result = -1;
        if (s.equals(""))
            return result;

        List<String> sListLetters = List.of(s.split(""));

        for (String letter : sListLetters) {
            if (result != -1)
                break;

            int frequency = Collections.frequency(sListLetters, letter);
            if (frequency == 1) {
                result = sListLetters.indexOf(letter);
            }
        }

        return result;
    }

}
