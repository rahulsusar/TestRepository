package learn.arrayscollections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Project 05 — Arrays and Collections
 *
 * Concepts covered:
 *   - Arrays (fixed size) and Arrays utility
 *   - List / Set / Map / Queue (Deque)
 *   - Common implementations and when to choose them
 *   - Iteration, sorting, unmodifiable views
 *   - Factory methods: List.of, Set.of, Map.of
 *
 * Run:  mvn -pl 05-arrays-collections exec:java
 */
public class ArraysCollectionsDemo {

    public static void main(String[] args) {
        section("1. Arrays");
        int[] nums = {5, 1, 4, 2};
        Arrays.sort(nums);
        System.out.println("sorted = " + Arrays.toString(nums));
        System.out.println("binarySearch(4) = " + Arrays.binarySearch(nums, 4));
        int[] copy = Arrays.copyOf(nums, nums.length + 1);
        copy[copy.length - 1] = 9;
        System.out.println("grown copy = " + Arrays.toString(copy));

        section("2. List (ordered, allows duplicates)");
        List<String> names = new ArrayList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("Ada");
        names.add(1, "Alan");
        System.out.println(names);
        System.out.println("get(0)=" + names.get(0) + " size=" + names.size());

        // Immutable list from factory (nulls not allowed)
        List<Integer> scores = List.of(90, 85, 100);
        System.out.println("List.of → " + scores);

        section("3. Set (unique elements)");
        Set<String> languages = new HashSet<>();
        languages.add("Java");
        languages.add("Kotlin");
        languages.add("Java"); // ignored
        System.out.println("HashSet → " + languages);

        Set<String> sorted = new TreeSet<>(languages);
        sorted.add("Scala");
        System.out.println("TreeSet (sorted) → " + sorted);
        System.out.println("Set.of → " + Set.of("a", "b", "c"));

        section("4. Map (key → value)");
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Ada", 36);
        ages.put("Grace", 85);
        ages.putIfAbsent("Ada", 99); // no-op because key exists
        ages.merge("Alan", 41, Integer::sum);
        ages.forEach((k, v) -> System.out.println(k + " → " + v));

        Map<String, Integer> ordered = new LinkedHashMap<>();
        ordered.put("first", 1);
        ordered.put("second", 2);
        System.out.println("LinkedHashMap preserves insert order: " + ordered);
        System.out.println("Map.of → " + Map.of("x", 1, "y", 2));

        section("5. Deque as stack / queue");
        Deque<String> deque = new ArrayDeque<>();
        deque.addLast("A"); // queue: enqueue
        deque.addLast("B");
        System.out.println("pollFirst (queue) = " + deque.pollFirst());
        deque.push("X");    // stack: push
        deque.push("Y");
        System.out.println("pop (stack) = " + deque.pop());

        section("6. Sorting and unmodifiable views");
        List<String> cities = new ArrayList<>(List.of("Zurich", "Austin", "Berlin"));
        cities.sort(Comparator.naturalOrder());
        System.out.println("sorted cities = " + cities);
        cities.sort(Comparator.comparingInt(String::length));
        System.out.println("by length     = " + cities);

        List<String> frozen = Collections.unmodifiableList(cities);
        System.out.println("unmodifiable view = " + frozen);
        // frozen.add("Paris"); // throws UnsupportedOperationException
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
