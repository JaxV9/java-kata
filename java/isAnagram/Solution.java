package isAnagram;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class Solution {
    public static void main(String[] args) {
        Anagrams an = new Anagrams();
        check(an.isAnagram("listen", "silent"), true);
        check(an.isAnagram("rat", "car"), false);
        check(an.isAnagram("a", "ab"), false);
        check(an.isAnagram("", ""), true);
        check(an.isAnagram("a", "a"), true);
        check(an.isAnagram("a", "b"), false);
        check(an.isAnagram("ab", "ba"), true);
        check(an.isAnagram("abc", "abc"), true);
        check(an.isAnagram("abc", "ab"), false);
        check(an.isAnagram("aa", "a"), false);
        check(an.isAnagram("aab", "abb"), false);
        check(an.isAnagram("Aa", "aA"), true);
        check(an.isAnagram("ab".repeat(50000), "ba".repeat(50000)), true);
        check(an.isAnagram("a".repeat(100000), "a".repeat(99999) + "b"), false);
    }

    static void check(boolean result, boolean expected) {
        System.out.println((result == expected ? "OK " : "KO ")
                + "Result=" + result + " Expected=" + expected);
    }
}

class Anagrams {
    boolean isAnagram(String a, String b) {
        List<String> aList = new ArrayList<>(List.of(a.split("")));
        List<String> bList = new ArrayList<>(List.of(b.split("")));
        Map<String, Long> aMap = aList.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map<String, Long> bMap = bList.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return aMap.equals(bMap);
    }
}