package prefixes;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Prefixes p = new Prefixes();

        check(p.longestCommonPrefix(new String[] { "flower", "flow", "flight" }), "fl");
        check(p.longestCommonPrefix(new String[] { "dog", "racecar", "car" }), "");
        check(p.longestCommonPrefix(new String[] { "alone" }), "alone");
        check(p.longestCommonPrefix(new String[] { "a" }), "a");
        check(p.longestCommonPrefix(new String[] { "" }), "");
        check(p.longestCommonPrefix(new String[] { "", "abc" }), "");
        check(p.longestCommonPrefix(new String[] { "abc", "", "abd" }), "");
        check(p.longestCommonPrefix(new String[] { "abc", "abc", "abc" }), "abc");
        check(p.longestCommonPrefix(new String[] { "abc", "ab", "a" }), "a");
        check(p.longestCommonPrefix(new String[] { "ab", "abc" }), "ab");
        check(p.longestCommonPrefix(new String[] { "abc", "ab" }), "ab");
        check(p.longestCommonPrefix(new String[] { "a", "b" }), "");
        check(p.longestCommonPrefix(new String[] { "cir", "car" }), "c");
        check(p.longestCommonPrefix(
                new String[] { "interview", "internet", "interval", "internal" }), "inter");

        String base = "p".repeat(100000);
        check(p.longestCommonPrefix(new String[] { base + "a", base + "b", base + "c" }), base);
    }

    static void check(String result, String expected) {
        boolean ok = result.equals(expected);
        System.out.println((ok ? "OK " : "KO ")
                + (expected.length() > 50 ? "longueur=" + result.length()
                        : "Result=[" + result + "] Expected=[" + expected + "]"));
    }
}

class Prefixes {

    String longestCommonPrefix(String[] words) {
        if (words.length == 0)
            return "";
        if (words.length == 1)
            return words[0];

        List<String> result = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            String currentWord = words[i];
            int currentWordSize = currentWord.length();
            if (currentWordSize == 0)
                return "";
            for (int j = 0; j < currentWordSize; j++) {
                String letter = String.valueOf(currentWord.charAt(j));
                if (result.isEmpty() && i == 0) {
                    result.add(letter);
                    continue;
                }
                if (i == 0) {
                    result.add(letter);
                }
                if (result.size() > currentWordSize) {
                    result = result.subList(0, currentWordSize);
                }
                if (j + 1 > result.size())
                    break;
                if (!result.get(j).equals(letter)) {
                    if (j == 0)
                        return "";
                    result = result.subList(0, j);
                    break;
                }
                if (result.get(j).equals(letter))
                    continue;
            }
        }

        return String.join("", result);
    }
}