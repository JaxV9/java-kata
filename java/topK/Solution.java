package topK;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Frequency f = new Frequency();
        List<String> fruits = List.of("pomme", "poire", "pomme", "kiwi", "poire", "pomme", "kiwi");

        check(f.topK(fruits, 2), List.of("pomme", "kiwi"));
        check(f.topK(fruits, 3), List.of("pomme", "kiwi", "poire"));
        check(f.topK(fruits, 0), List.of());
        check(f.topK(fruits, 10), List.of("pomme", "kiwi", "poire"));
        check(f.topK(List.of(), 3), List.of());
        check(f.topK(List.of("c", "a", "b"), 2), List.of("a", "b"));
        check(f.topK(List.of("x", "x", "x"), 1), List.of("x"));
        check(f.topK(List.of("b", "a", "c", "c", "b", "a"), 2), List.of("a", "b"));
        check(f.topK(List.of("z", "z", "z", "a", "b"), 2), List.of("z", "a"));

        List<String> big = new ArrayList<>();
        for (int i = 0; i < 100000; i++)
            big.add("w" + (i % 1000));
        check(f.topK(big, 3), List.of("w0", "w1", "w10"));
    }

    static void check(List<String> result, List<String> expected) {
        System.out.println((result.equals(expected) ? "OK " : "KO ")
                + "Result=" + result + " Expected=" + expected);
    }
}

class Frequency {
    List<String> topK(List<String> words, int k) {
        List<String> result = new ArrayList<>();
        Map<String, Integer> keyWords = new HashMap<>();

        for (String word : words) {
            if (keyWords.containsKey(word)) {
                int currentFrequency = keyWords.get(word) + 1;
                keyWords.put(word, currentFrequency);
            } else {
                keyWords.put(word, 1);
            }
        }

        for (String key : keyWords.keySet()) {
            result.add(key);
        }

        result.sort((a, b) -> {
            int byFrequency = keyWords.get(b).compareTo(keyWords.get(a));
            if (byFrequency != 0)
                return byFrequency;
            return a.compareTo(b);
        });

        return k > result.size() ? result : result.subList(0, k);
    }

}