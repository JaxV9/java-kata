package compression;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Compression c = new Compression();

        check(c.rle("aaabbc"), "a3b2c1");
        check(c.rle("abc"), "a1b1c1");
        check(c.rle("aabaa"), "a2b1a2");
        check(c.rle(""), "");
        check(c.rle("a"), "a1");
        check(c.rle("aa"), "a2");
        check(c.rle("ab"), "a1b1");
        check(c.rle("aabbaa"), "a2b2a2");
        check(c.rle("AAaa"), "A2a2");
        check(c.rle("a".repeat(12) + "b"), "a12b1");
        check(c.rle("z".repeat(10)), "z10");
        check(c.rle("x".repeat(100)), "x100");
    }

    static void check(String result, String expected) {
        System.out.println((result.equals(expected) ? "OK " : "KO ")
                + "Result=[" + result + "] Expected=[" + expected + "]");
    }
}

class Compression {

    String rle(String s) {
        if (s.isEmpty())
            return "";

        List<String> sTemp = new ArrayList<>();
        sTemp.addAll(List.of(s.split("")));

        List<String> result = new ArrayList<>();
        String loopTemp = "";
        int count = 1;
        int index = 0;
        if (sTemp.size() == 1)
            return s + String.valueOf(1);

        for (String value : sTemp) {
            if (loopTemp.equals("")) {
                loopTemp = value;
                index++;
                continue;
            }
            ;
            if (value.equals(loopTemp)) {
                count++;
            } else {
                result.add(loopTemp + String.valueOf(count));
                loopTemp = value;
                count = 1;
            }
            if (index == (sTemp.size() - 1)) {
                result.add(loopTemp + String.valueOf(count));
            }
            index++;
        }
        return String.join("", result);
    }

}