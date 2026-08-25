package learn.java25features;

import module java.base;

/**
 * Project 14 — Java 25 Specific Features (JDK 25 LTS)
 *
 * JEPs demonstrated:
 *   - JEP 511: Module Import Declarations  (import module java.base)
 *   - JEP 513: Flexible Constructor Bodies (statements before super/this)
 *   - JEP 506: Scoped Values (finalized)
 *   - JEP 502: Stable Values (preview)
 *   - JEP 505: Structured Concurrency (preview)
 *   - JEP 507: Primitive Types in Patterns (preview)
 *   - JEP 512: Compact Source Files / Instance Main — see CompactHello.java
 *
 * Run:
 *   mvn -pl 14-java25-features compile exec:java
 *
 * Or manually:
 *   javac --release 25 --enable-preview ... && java --enable-preview ...
 */
public class Java25Demo {

    // JEP 506 — ScopedValue: immutable, inheritable context without ThreadLocal mutability
    static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();

    // JEP 502 — StableValue: set-once lazy constant (preview)
    static final StableValue<String> APP_CONFIG = StableValue.of();

    public static void main(String[] args) throws Exception {
        section("1. Module import declarations (JEP 511)");
        // Because of `import module java.base`, List/Map/etc. resolve without per-type imports
        var numbers = List.of(1, 2, 3, 4, 5);
        var squares = numbers.stream().map(n -> n * n).toList();
        System.out.println("squares via module import = " + squares);

        section("2. Flexible constructor bodies (JEP 513)");
        Employee emp = new Employee("Ada", 1);
        System.out.println(emp);

        section("3. Scoped values (JEP 506)");
        ScopedValue.where(REQUEST_ID, "req-42").run(() -> {
            System.out.println("inside scope: " + REQUEST_ID.get());
            handleRequest();
        });
        System.out.println("outside scope bound? " + REQUEST_ID.isBound());

        section("4. Stable values (JEP 502, preview)");
        String config = APP_CONFIG.orElseSet(() -> {
            System.out.println("(computing expensive config once)");
            return "mode=learning;jdk=25";
        });
        System.out.println("config = " + config);
        System.out.println("second read = " + APP_CONFIG.orElseThrow()); // no recomputation

        section("5. Structured concurrency (JEP 505, preview)");
        structuredFetch();

        section("6. Primitive types in patterns (JEP 507, preview)");
        for (Object value : List.of(42, 3, "hi", 9.5)) {
            System.out.println(value + " → " + describePrimitive(value));
        }

        section("7. Compact source files (JEP 512)");
        System.out.println("""
                See CompactHello.java in this module.
                Run with:  java CompactHello.java
                (no class declaration, instance main allowed)
                """);
    }

    static void handleRequest() {
        // Child call sees the same scoped binding
        System.out.println("handler still sees " + REQUEST_ID.orElse("missing"));
    }

    static void structuredFetch() throws Exception {
        // Open a scope; fork subtasks; join; fail fast on errors
        try (var scope = StructuredTaskScope.open(
                StructuredTaskScope.Joiner.allSuccessfulOrThrow())) {
            var user = scope.fork(() -> fetch("user-service"));
            var order = scope.fork(() -> fetch("order-service"));
            scope.join(); // waits for success of all (or throws)
            System.out.println("user  = " + user.get());
            System.out.println("order = " + order.get());
        }
    }

    static String fetch(String service) throws InterruptedException {
        Thread.sleep(30);
        return service + ":ok";
    }

    static String describePrimitive(Object value) {
        return switch (value) {
            case int i when i > 10 -> "large int " + i;
            case int i -> "small int " + i;
            case double d -> "double " + d;
            case String s -> "string '" + s + "'";
            default -> "other";
        };
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}

class Person {
    final String name;

    Person(String name) {
        this.name = name;
        System.out.println("Person constructed: " + name);
    }
}

/**
 * JEP 513 — Flexible constructor bodies:
 * You may validate / initialize fields BEFORE calling super(...).
 */
class Employee extends Person {
    final int id;

    Employee(String name, int id) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name required");
        }
        if (id <= 0) {
            throw new IllegalArgumentException("id must be positive");
        }
        // Field initialization before super is now allowed
        this.id = id;
        super(name);
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }
}
