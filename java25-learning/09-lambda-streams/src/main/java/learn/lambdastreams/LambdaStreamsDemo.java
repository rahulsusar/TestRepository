package learn.lambdastreams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Project 09 — Lambdas and Streams
 *
 * Concepts covered:
 *   - Lambda expressions and method references
 *   - Core functional interfaces (Predicate, Function, Consumer, Supplier)
 *   - Stream pipeline: source → intermediate → terminal
 *   - map / filter / flatMap / sorted / distinct
 *   - Collectors (groupingBy, joining, partitioningBy)
 *   - Optional interaction and primitive streams
 *
 * Run:  mvn -pl 09-lambda-streams exec:java
 */
public class LambdaStreamsDemo {

    public static void main(String[] args) {
        section("1. Lambdas and method references");
        Predicate<String> longWord = s -> s.length() > 4;
        Function<String, Integer> len = String::length;
        System.out.println("longWord(\"Java\")? " + longWord.test("Java"));
        System.out.println("len(\"Streams\") = " + len.apply("Streams"));

        List<String> words = List.of("lambda", "stream", "java", "collector", "map");
        words.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        section("2. Filter / map / sorted / collect");
        List<String> result = words.stream()
                .filter(w -> w.length() >= 4)
                .map(String::toUpperCase)
                .sorted()
                .toList(); // unmodifiable (Java 16+)
        System.out.println(result);

        section("3. flatMap");
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4, 5));
        List<Integer> flat = nested.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println("flatMap → " + flat);

        section("4. Collectors");
        record Person(String name, String city, int age) {}
        List<Person> people = List.of(
                new Person("Ada", "London", 36),
                new Person("Grace", "NYC", 85),
                new Person("Alan", "London", 41),
                new Person("Barbara", "NYC", 90)
        );

        Map<String, List<Person>> byCity = people.stream()
                .collect(Collectors.groupingBy(Person::city));
        byCity.forEach((city, list) -> System.out.println(city + " → " + list));

        String names = people.stream()
                .map(Person::name)
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("joining → " + names);

        Map<Boolean, List<Person>> elders = people.stream()
                .collect(Collectors.partitioningBy(p -> p.age() >= 65));
        System.out.println("elders partition → " + elders.get(true).stream()
                .map(Person::name).toList());

        section("5. Reduction and Optional");
        Optional<Person> oldest = people.stream()
                .max(Comparator.comparingInt(Person::age));
        oldest.ifPresent(p -> System.out.println("oldest = " + p.name()));

        int ageSum = people.stream().mapToInt(Person::age).sum();
        System.out.println("sum of ages = " + ageSum);

        section("6. Primitive streams and infinite sources");
        int sumSquares = IntStream.rangeClosed(1, 5)
                .map(n -> n * n)
                .sum();
        System.out.println("1²+…+5² = " + sumSquares);

        List<Integer> firstEvens = Stream.iterate(0, n -> n + 2)
                .limit(5)
                .toList();
        System.out.println("first evens = " + firstEvens);
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
