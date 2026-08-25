package learn.jpms;

/**
 * Project 13 — Java Platform Module System (JPMS)
 *
 * Concepts covered:
 *   - module-info.java (module declaration)
 *   - exports / requires
 *   - Strong encapsulation of internal packages
 *   - Running as a named module
 *
 * This module exports only learn.jpms and keeps learn.jpms.internal hidden.
 *
 * Run:  mvn -pl 13-jpms-modules exec:java
 */
public class JpmsDemo {

    public static void main(String[] args) {
        section("1. Who am I?");
        Module module = JpmsDemo.class.getModule();
        System.out.println("module name     = " + module.getName());
        System.out.println("isNamed module? = " + module.isNamed());

        section("2. Exported API");
        Greeter greeter = new Greeter();
        System.out.println(greeter.hello("modular world"));

        section("3. Encapsulation note");
        System.out.println("""
                Package learn.jpms.internal is NOT exported in module-info.java.
                Other modules cannot access InternalSecret at compile time.
                Same-module code still can:
                """ + learn.jpms.internal.InternalSecret.token());

        section("4. Module descriptor essentials");
        System.out.println("""
                module learn.jpms {
                    exports learn.jpms;          // public API visible to others
                    // does NOT export learn.jpms.internal
                }

                Another module would declare:
                  requires learn.jpms;
                """);
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
