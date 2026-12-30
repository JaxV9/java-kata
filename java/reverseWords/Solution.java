package reverseWords;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Words w = new Words();

        check(w.reverseWords("  the sky  is blue "), "blue is sky the");
        check(w.reverseWords("hello"), "hello");
        check(w.reverseWords(""), "");
        check(w.reverseWords("   "), "");
        check(w.reverseWords("a b"), "b a");
        check(w.reverseWords(" hello"), "hello");
        check(w.reverseWords("hello "), "hello");
        check(w.reverseWords("one  two   three"), "three two one");
        check(w.reverseWords("a good   example"), "example good a");
        check(w.reverseWords("  a  "), "a");
    }

    static void check(String result, String expected) {
        System.out.println((result.equals(expected) ? "OK " : "KO ")
                + "Result=[" + result + "] Expected=[" + expected + "]");
    }
}

class Words {

    String reverseWords(String s) {
        List<String> result = new ArrayList<>();
        result.addAll(List.of(s.split(" ")));
        Collections.reverse(result);
        result.removeIf(res -> res.equals(""));
        return String.join(" ", result).trim();
    }

}