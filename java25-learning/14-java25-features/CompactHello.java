/**
 * JEP 512 — Compact Source Files and Instance Main Methods
 *
 * This file has:
 *   - no package declaration
 *   - no class declaration
 *   - an instance main() method
 *
 * The Java launcher implicitly wraps it in a class for you.
 *
 * Run from this directory:
 *   java CompactHello.java
 *
 * Or after compiling with javac (implicit class compilation also supported by launcher).
 */
void main() {
    IO.println("Hello from a compact source file on Java 25!");
    IO.println("2 + 2 = " + (2 + 2));
}
