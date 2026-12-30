package wordCount;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class Solution {
    public static void main(String[] args) {
        Counter c = new Counter();

        check(c.wordCount("Le chat et le chien et le rat"),
                "{chat=1, chien=1, et=2, le=3, rat=1}");
        check(c.wordCount(""), "{}");
        check(c.wordCount("a"), "{a=1}");
        check(c.wordCount("a a a"), "{a=3}");
        check(c.wordCount("Le le LE"), "{le=3}");
        check(c.wordCount("a  b   a"), "{a=2, b=1}");
        check(c.wordCount("  a b  "), "{a=1, b=1}");
        check(c.wordCount("   "), "{}");
        check(c.wordCount("z b a"), "{a=1, b=1, z=1}");
        check(c.wordCount("b a b A"), "{a=2, b=2}");

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100000; i++) {
            sb.append((i / 1000) % 2 == 0 ? "W" : "w").append(i % 1000).append(' ');
        }
        Map<String, Integer> big = c.wordCount(sb.toString());
        String s = big.toString();
        boolean ok = big.size() == 1000
                && s.startsWith("{w0=100, w1=100, w10=100, w100=100, w101=100")
                && big.values().stream().allMatch(v -> v == 100);
        System.out.println((ok ? "OK " : "KO ") + "gros test, taille=" + big.size());
    }

    static void check(Map<String, Integer> result, String expected) {
        String r = result.toString();
        System.out.println((r.equals(expected) ? "OK " : "KO ")
                + "Result=" + r + " Expected=" + expected);
    }
}

class Counter {
    Map<String, Integer> wordCount(String text) {

        if (text.equals(""))
            return new HashMap<String, Integer>();

        List<String> textList = new ArrayList<>();
        textList.addAll(List.of(text.split(" ")));
        textList = textList.stream().map(word -> word.toLowerCase()).sorted().toList();

        Map<String, Integer> result = textList.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.summingInt(word -> 1)));

        return result;
    }
}