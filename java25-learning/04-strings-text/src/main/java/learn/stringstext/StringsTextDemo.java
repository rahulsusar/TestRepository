package learn.stringstext;

/**
 * Project 04 — Strings and Text
 *
 * Concepts covered:
 *   - String immutability and interning basics
 *   - Common String APIs
 *   - StringBuilder / StringBuffer for mutation
 *   - Text blocks (""")
 *   - Formatted strings (formatted / String.format)
 *   - Character vs code points
 *
 * Run:  mvn -pl 04-strings-text exec:java
 */
public class StringsTextDemo {

    public static void main(String[] args) {
        section("1. Immutability");
        String a = "Java";
        String b = a.concat(" 25"); // returns a NEW string
        System.out.println("a=" + a + "  b=" + b); // a unchanged

        section("2. Useful String methods");
        String s = "  Hello, Java 25  ";
        System.out.println("trim      → '" + s.trim() + "'");
        System.out.println("strip     → '" + s.strip() + "'"); // Unicode-aware
        System.out.println("toLower   → " + s.strip().toLowerCase());
        System.out.println("contains  → " + s.contains("Java"));
        System.out.println("startsWith→ " + s.strip().startsWith("Hello"));
        System.out.println("repeat    → " + "ha".repeat(3));
        System.out.println("isBlank   → " + "   ".isBlank());

        section("3. StringBuilder (mutable, not thread-safe)");
        StringBuilder sb = new StringBuilder();
        sb.append("Java").append(' ').append(25).append('!');
        sb.insert(0, "Welcome to ");
        System.out.println(sb);
        System.out.println("reverse → " + sb.reverse());

        section("4. Text blocks");
        String json = """
                {
                  "language": "Java",
                  "version": 25,
                  "lts": true
                }
                """;
        System.out.println(json);

        String sql = """
                SELECT id, name
                FROM users
                WHERE active = true
                ORDER BY name
                """;
        System.out.println(sql);

        section("5. Formatting");
        String line = "User %s scored %.1f%%".formatted("Ada", 97.5);
        System.out.println(line);
        System.out.printf("pi ≈ %.4f%n", Math.PI);

        section("6. Equality: == vs equals");
        String x = "hello";
        String y = "hello";
        String z = new String("hello");
        System.out.println("x == y (interned literals)? " + (x == y));
        System.out.println("x == z (new object)?        " + (x == z));
        System.out.println("x.equals(z)?                " + x.equals(z));

        section("7. Code points (emoji-safe length)");
        String emoji = "A😀B";
        System.out.println("char length (UTF-16 units) = " + emoji.length()); // 4
        System.out.println("code point count           = " + emoji.codePointCount(0, emoji.length())); // 3
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
