package learn.modernjava;

import java.util.List;

/**
 * Project 12 — Modern Java (records, sealed types, pattern matching, switch)
 *
 * Concepts covered:
 *   - Records (compact immutable data carriers)
 *   - Sealed classes / interfaces (controlled hierarchies)
 *   - Pattern matching for switch (type patterns)
 *   - Record patterns
 *   - Switch expressions with when clauses (guards)
 *
 * Run:  mvn -pl 12-modern-java exec:java
 */
public class ModernJavaDemo {

    public static void main(String[] args) {
        section("1. Records");
        Point p = new Point(3, 4);
        System.out.println(p);                 // auto toString
        System.out.println("x=" + p.x());      // accessor
        System.out.println("magnitude=" + p.magnitude());
        System.out.println("equals? " + p.equals(new Point(3, 4)));

        section("2. Sealed hierarchy");
        List<Shape> shapes = List.of(
                new Circle(2),
                new Rectangle(3, 4),
                new Square(5)
        );
        for (Shape shape : shapes) {
            System.out.println(describe(shape) + " area=" + shape.area());
        }

        section("3. Pattern matching for switch + record patterns");
        Object[] values = {p, "hello", 42, new Circle(1.5), null};
        for (Object value : values) {
            System.out.println(classify(value));
        }

        section("4. Nested record patterns");
        PathSegment segment = new PathSegment(new Point(0, 0), new Point(3, 4));
        System.out.println(summarize(segment));
    }

    static String describe(Shape shape) {
        // Exhaustive switch over a sealed hierarchy — no default required
        return switch (shape) {
            case Circle c -> "Circle(r=" + c.radius() + ")";
            case Rectangle r -> "Rectangle(" + r.width() + "x" + r.height() + ")";
            case Square s -> "Square(side=" + s.side() + ")";
        };
    }

    static String classify(Object value) {
        return switch (value) {
            case null -> "null";
            case String s when s.length() > 3 -> "long string: " + s;
            case String s -> "short string: " + s;
            case Integer i when i > 0 -> "positive int: " + i;
            case Integer i -> "non-positive int: " + i;
            case Point(int x, int y) -> "point at (" + x + "," + y + ")";
            case Circle(double r) -> "circle r=" + r;
            default -> "other: " + value;
        };
    }

    static String summarize(PathSegment segment) {
        return switch (segment) {
            case PathSegment(Point(int x1, int y1), Point(int x2, int y2)) ->
                    "segment from (%d,%d) to (%d,%d)".formatted(x1, y1, x2, y2);
        };
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}

/** Immutable data carrier with auto equals/hashCode/toString/accessors. */
record Point(int x, int y) {
    // Compact canonical constructor — validate without repeating field assignments
    Point {
        if (x < -1000 || y < -1000) {
            throw new IllegalArgumentException("out of range");
        }
    }

    double magnitude() {
        return Math.hypot(x, y);
    }
}

record PathSegment(Point from, Point to) {}

sealed interface Shape permits Circle, Rectangle, Square {
    double area();
}

record Circle(double radius) implements Shape {
    @Override public double area() { return Math.PI * radius * radius; }
}

record Rectangle(double width, double height) implements Shape {
    @Override public double area() { return width * height; }
}

record Square(double side) implements Shape {
    @Override public double area() { return side * side; }
}
