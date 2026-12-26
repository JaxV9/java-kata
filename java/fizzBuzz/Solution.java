import java.io.*;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Solution {
    public static void main(String[] args) {
        Games g = new Games();

        check(g.fizzBuzz(15), List.of("1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8",
                "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz"));
        check(g.fizzBuzz(0), List.of());
        check(g.fizzBuzz(1), List.of("1"));
        check(g.fizzBuzz(2), List.of("1", "2"));
        check(g.fizzBuzz(3), List.of("1", "2", "Fizz"));
        check(g.fizzBuzz(5), List.of("1", "2", "Fizz", "4", "Buzz"));
        check(g.fizzBuzz(30), List.of("1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8",
                "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz", "16", "17", "Fizz",
                "19", "Buzz", "Fizz", "22", "23", "Fizz", "Buzz", "26", "Fizz", "28", "29",
                "FizzBuzz"));

        List<String> big = g.fizzBuzz(100000);
        checkValue(big.size(), 100000, "taille");
        checkValue(big.get(14), "FizzBuzz", "15");
        checkValue(big.get(99989), "FizzBuzz", "99990");
        checkValue(big.get(99990), "99991", "99991");
        checkValue(big.get(99999), "Buzz", "100000");
    }

    static void check(List<String> result, List<String> expected) {
        System.out.println((result.equals(expected) ? "OK " : "KO ")
                + "Result=" + result + " Expected=" + expected);
    }

    static void checkValue(Object result, Object expected, String label) {
        System.out.println((result.equals(expected) ? "OK " : "KO ")
                + label + " Result=" + result + " Expected=" + expected);
    }
}

class Games {
    List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>();

        for (int i = 1; i < n + 1; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                result.add("FizzBuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }

        return result;
    }
}