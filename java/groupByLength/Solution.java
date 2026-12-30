package groupByLength;

import java.util.*;
import java.util.stream.Collectors;

class Solution {
        public static void main(String[] args) {
                Grouping g = new Grouping();

                check(g.groupByLength(List.of("a", "bb", "cc", "d", "eee")),
                                Map.of(1, List.of("a", "d"), 2, List.of("bb", "cc"), 3, List.of("eee")));
                check(g.groupByLength(List.of()), Map.of());
                check(g.groupByLength(List.of("abc")), Map.of(3, List.of("abc")));
                check(g.groupByLength(List.of("ab", "cd", "ef")),
                                Map.of(2, List.of("ab", "cd", "ef")));
                check(g.groupByLength(List.of("", "a", "")),
                                Map.of(0, List.of("", ""), 1, List.of("a")));
                check(g.groupByLength(List.of("aa", "aa")), Map.of(2, List.of("aa", "aa")));
                check(g.groupByLength(List.of("cc", "aa", "bb")),
                                Map.of(2, List.of("cc", "aa", "bb")));
                check(g.groupByLength(List.of("a", "aaaa")),
                                Map.of(1, List.of("a"), 4, List.of("aaaa")));

                List<String> big = new ArrayList<>();
                Map<Integer, List<String>> expectedBig = new HashMap<>();
                for (int i = 0; i < 100000; i++) {
                        int len = (i % 10) + 1;
                        String word = "x".repeat(len);
                        big.add(word);
                        expectedBig.computeIfAbsent(len, k -> new ArrayList<>()).add(word);
                }
                check(g.groupByLength(big), expectedBig);
        }

        static void check(Map<Integer, List<String>> result, Map<Integer, List<String>> expected) {
                boolean ok = result.equals(expected);
                System.out.println((ok ? "OK " : "KO ")
                                + (expected.size() > 5 ? "clés=" + result.keySet()
                                                : "Result=" + result + " Expected=" + expected));
        }
}

record Person(String name, int age) {
}

class Grouping {
        Map<Integer, List<String>> groupByLength(List<String> words) {
                Map<Integer, List<String>> result = words.stream()
                                .collect(Collectors.groupingBy(word -> word.length()));
                return result;
        }
}