package java.palindrome;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Palindrome p = new Palindrome();

        check(p.isPalindrome("A man, a plan, a canal: Panama"), true);
        check(p.isPalindrome("race a car"), false);
        check(p.isPalindrome(""), true);
        check(p.isPalindrome("a"), true);
        check(p.isPalindrome("ab"), false);
        check(p.isPalindrome("Aa"), true);
        check(p.isPalindrome(".,"), true);
        check(p.isPalindrome("ab_a"), true);
        check(p.isPalindrome("0P"), false);
        check(p.isPalindrome("12321"), true);
        check(p.isPalindrome("1a2"), false);
        check(p.isPalindrome("No 'x' in Nixon"), true);
        check(p.isPalindrome("Madam, I'm Adam"), true);
    }

    static void check(boolean result, boolean expected) {
        System.out.println((result == expected ? "OK " : "KO ")
                + "Result=" + result + " Expected=" + expected);
    }
}

class Palindrome {

    boolean isPalindrome(String s) {
        String sCopy = s.replaceAll("\\p{P}", "");
        sCopy = sCopy.replaceAll(" ", "");
        sCopy = sCopy.toLowerCase();
        List<String> order1 = new ArrayList<>();
        List<String> order2 = new ArrayList<>();

        order1.addAll(List.of(sCopy.split("")));
        order2.addAll(List.of(sCopy.split("")));
        order1.remove(" ");
        order2.remove(" ");
        Collections.reverse(order2);
        String order1String = String.join("", order1);
        String order2String = String.join("", order2);
        return order1String.equals(order2String);
    }

}