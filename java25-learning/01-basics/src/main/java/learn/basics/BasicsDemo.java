package learn.basics;

/**
 * Project 01 — Java Basics
 *
 * Concepts covered:
 *   - Primitive types vs reference types
 *   - Variables, literals, var (local type inference)
 *   - Operators (arithmetic, relational, logical, bitwise)
 *   - Control flow (if/else, switch expression, loops)
 *   - Methods (overloading, parameters, return types)
 *   - Arrays (brief intro — deeper in project 05)
 *   - Scope and final
 *
 * Run:  mvn -pl 01-basics exec:java
 */
public class BasicsDemo {

    public static void main(String[] args) {
        section("1. Primitive types");
        primitives();

        section("2. Reference types and var");
        referencesAndVar();

        section("3. Operators");
        operators();

        section("4. Control flow");
        controlFlow();

        section("5. Methods and overloading");
        System.out.println("add(2, 3)      = " + add(2, 3));
        System.out.println("add(2.5, 3.1)  = " + add(2.5, 3.1));
        System.out.println("greet(\"Ada\")  = " + greet("Ada"));

        section("6. final and scope");
        finalAndScope();
    }

    static void primitives() {
        // Integer family (signed, two's complement)
        byte b = 127;                 // 8-bit
        short s = 32_767;             // 16-bit; underscores aid readability
        int i = 2_147_483_647;        // 32-bit (default integer literal)
        long l = 9_223_372_036_854_775_807L; // 64-bit; L suffix required

        // Floating point (IEEE 754)
        float f = 3.14f;              // f suffix required
        double d = 3.141592653589793; // default floating literal

        // Character and boolean
        char c = 'J';                  // 16-bit Unicode code unit
        boolean ok = true;

        System.out.printf("byte=%d short=%d int=%d long=%d%n", b, s, i, l);
        System.out.printf("float=%f double=%f char=%c boolean=%b%n", f, d, c, ok);

        // Casting: widening is implicit; narrowing needs an explicit cast
        int widened = b;              // byte → int (safe)
        byte narrowed = (byte) i;     // may lose information
        System.out.println("narrowed from large int → " + narrowed);
    }

    static void referencesAndVar() {
        // Reference types point to objects on the heap
        String name = "Java 25";
        Integer boxed = 42;           // autoboxing: int → Integer

        // var: local type inference (type is still static and known at compile time)
        var message = "Hello, " + name;
        var count = 10;               // inferred as int
        System.out.println(message + " | count=" + count + " | boxed=" + boxed);

        // null is only valid for reference types
        String maybe = null;
        System.out.println("maybe is null? " + (maybe == null));
    }

    static void operators() {
        int a = 10, b = 3;
        System.out.println("a+b=" + (a + b) + " a/b=" + (a / b) + " a%b=" + (a % b));
        System.out.println("a==b? " + (a == b) + " a>b? " + (a > b));
        System.out.println("true && false = " + (true && false));
        System.out.println("true || false = " + (true || false));
        System.out.println("~a (bitwise NOT) = " + (~a));
        System.out.println("a << 1 = " + (a << 1) + "  a >> 1 = " + (a >> 1));

        // Ternary
        String label = a > b ? "a wins" : "b wins";
        System.out.println(label);
    }

    static void controlFlow() {
        int score = 85;

        // Classic if / else-if / else
        if (score >= 90) {
            System.out.println("Grade A");
        } else if (score >= 80) {
            System.out.println("Grade B");
        } else {
            System.out.println("Below B");
        }

        // Switch expression (returns a value; arrows avoid fall-through)
        String grade = switch (score / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            default -> "D or below";
        };
        System.out.println("switch expression grade = " + grade);

        // Loops
        System.out.print("for: ");
        for (int i = 1; i <= 3; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("while: ");
        int n = 3;
        while (n > 0) {
            System.out.print(n-- + " ");
        }
        System.out.println();

        System.out.print("enhanced for: ");
        int[] nums = {10, 20, 30};
        for (int value : nums) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    // Method overloading: same name, different parameter lists
    static int add(int x, int y) {
        return x + y;
    }

    static double add(double x, double y) {
        return x + y;
    }

    static String greet(String who) {
        return "Hello, " + who + "!";
    }

    static void finalAndScope() {
        final int MAX = 100; // cannot be reassigned
        // MAX = 200; // compile error
        System.out.println("MAX=" + MAX);

        {
            int blockScoped = 5; // visible only inside this block
            System.out.println("inside block: " + blockScoped);
        }
        // System.out.println(blockScoped); // would not compile
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
