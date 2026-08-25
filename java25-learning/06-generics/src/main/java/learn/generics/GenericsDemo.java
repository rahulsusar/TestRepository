package learn.generics;

import java.util.ArrayList;
import java.util.List;

/**
 * Project 06 — Generics
 *
 * Concepts covered:
 *   - Generic classes and methods
 *   - Type parameters and bounded types
 *   - Wildcards: ?, ? extends, ? super (PECS)
 *   - Type erasure (runtime reality)
 *   - Diamond operator and var with generics
 *
 * Run:  mvn -pl 06-generics exec:java
 */
public class GenericsDemo {

    public static void main(String[] args) {
        section("1. Generic class Box<T>");
        Box<String> quote = new Box<>("Hello generics");
        Box<Integer> number = new Box<>(42);
        System.out.println(quote.get() + " / " + number.get());

        section("2. Generic methods");
        System.out.println("first of list = " + first(List.of("a", "b", "c")));
        System.out.println("max(3, 9, 4)  = " + max(3, 9, 4));

        section("3. Bounded type parameters");
        NumberBox<Double> pi = new NumberBox<>(3.14);
        System.out.println("doubleValue = " + pi.doubleValue());

        section("4. Wildcards — PECS");
        // Producer Extends: reading from a structure of unknowns
        List<? extends Number> producers = List.of(1, 2.5, 3L);
        Number n = producers.get(0);
        System.out.println("extends Number → " + n);
        // producers.add(1); // illegal — cannot safely add

        // Consumer Super: writing into a structure that can accept Integer
        List<? super Integer> consumers = new ArrayList<Number>();
        consumers.add(10);
        consumers.add(20);
        System.out.println("super Integer → " + consumers);

        printAny(List.of("x", "y"));
        copy(List.of(1, 2, 3), new ArrayList<>());

        section("5. Type erasure reminder");
        List<String> strings = new ArrayList<>();
        List<Integer> ints = new ArrayList<>();
        System.out.println("raw runtime class equal? "
                + (strings.getClass() == ints.getClass())); // true — both are ArrayList
    }

    static <T> T first(List<T> list) {
        return list.getFirst(); // Java 21+ convenience
    }

    static <T extends Comparable<T>> T max(T a, T b, T c) {
        T m = a.compareTo(b) >= 0 ? a : b;
        return m.compareTo(c) >= 0 ? m : c;
    }

    static void printAny(List<?> list) {
        for (Object o : list) {
            System.out.println("? item = " + o);
        }
    }

    static <T> void copy(List<? extends T> src, List<? super T> dest) {
        for (T item : src) {
            dest.add(item);
        }
        System.out.println("copied → " + dest);
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}

class Box<T> {
    private T value;

    Box(T value) { this.value = value; }

    T get() { return value; }

    void set(T value) { this.value = value; }
}

class NumberBox<T extends Number> {
    private final T value;

    NumberBox(T value) { this.value = value; }

    double doubleValue() { return value.doubleValue(); }
}
