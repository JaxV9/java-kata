package adultNames;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        People p = new People();

        check(p.adultNames(List.of(
                new Person("Ana", 17), new Person("Ben", 25),
                new Person("Cléo", 30), new Person("Dan", 18))),
                "Ben, Cléo, Dan");
        check(p.adultNames(List.of(new Person("Ana", 17), new Person("Eli", 3))), "");
        check(p.adultNames(List.of()), "");
        check(p.adultNames(List.of(new Person("Ben", 25))), "Ben");
        check(p.adultNames(List.of(new Person("Dan", 18))), "Dan");
        check(p.adultNames(List.of(new Person("Ana", 17))), "");
        check(p.adultNames(List.of(new Person("Bébé", 0))), "");
        check(p.adultNames(List.of(
                new Person("Zoé", 40), new Person("Alice", 20), new Person("Marc", 33))),
                "Alice, Marc, Zoé");
        check(p.adultNames(List.of(
                new Person("Zoé", 10), new Person("Alice", 20), new Person("Marc", 5))),
                "Alice");

        List<Person> big = new ArrayList<>();
        StringJoiner expectedBig = new StringJoiner(", ");
        for (int i = 0; i < 100000; i++) {
            String name = "p" + String.format("%06d", i);
            int age = i % 40;
            big.add(new Person(name, age));
            if (age >= 18)
                expectedBig.add(name);
        }
        check(p.adultNames(big), expectedBig.toString());
    }

    static void check(String result, String expected) {
        boolean ok = result.equals(expected);
        System.out.println((ok ? "OK " : "KO ")
                + (expected.length() > 100 ? "longueur=" + result.length()
                        : "Result=[" + result + "] Expected=[" + expected + "]"));
    }
}

record Person(String name, int age) {
}

class People {
    String adultNames(List<Person> people) {
        List<String> newList = new ArrayList<>(people).stream()
                .filter(person -> person.age() >= 18)
                .sorted(Comparator.comparing(Person::name))
                .map(person -> person.name()).toList();

        String result = String.join(", ", newList);

        return result;
    }
}