package learn.exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Project 07 — Exception Handling
 *
 * Concepts covered:
 *   - Throwable hierarchy: Error vs Exception
 *   - Checked vs unchecked exceptions
 *   - try / catch / finally / multi-catch
 *   - try-with-resources (AutoCloseable)
 *   - throw / throws and custom exceptions
 *   - Exception chaining (cause)
 *
 * Run:  mvn -pl 07-exceptions exec:java
 */
public class ExceptionsDemo {

    public static void main(String[] args) {
        section("1. try / catch / finally");
        try {
            int result = divide(10, 0);
            System.out.println(result);
        } catch (ArithmeticException ex) {
            System.out.println("caught: " + ex.getMessage());
        } finally {
            System.out.println("finally always runs (cleanup)");
        }

        section("2. multi-catch");
        try {
            parseOrIndex("not-a-number", 99);
        } catch (NumberFormatException | IndexOutOfBoundsException ex) {
            System.out.println("multi-catch: " + ex.getClass().getSimpleName());
        }

        section("3. checked exceptions (must handle or declare)");
        try {
            readFirstLine();
        } catch (IOException ex) {
            System.out.println("IO failed: " + ex.getMessage());
        }

        section("4. try-with-resources");
        try (BufferedReader reader = new BufferedReader(new StringReader("line1\nline2"))) {
            System.out.println("read: " + reader.readLine());
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        } // reader.close() called automatically

        section("5. custom exception + chaining");
        try {
            withdraw(50, 100);
            withdraw(200, 100);
        } catch (InsufficientFundsException ex) {
            System.out.println("business error: " + ex.getMessage());
            System.out.println("cause: " + ex.getCause());
        }

        section("6. unchecked validation");
        try {
            requirePositive(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("validation: " + ex.getMessage());
        }
    }

    static int divide(int a, int b) {
        return a / b; // throws ArithmeticException (unchecked) if b == 0
    }

    static void parseOrIndex(String text, int index) {
        if (index > 10) {
            throw new IndexOutOfBoundsException("index too large: " + index);
        }
        Integer.parseInt(text);
    }

    static void readFirstLine() throws IOException {
        // Declaring throws IOException: callers must handle this checked exception
        Path missing = Path.of("definitely-missing-" + System.nanoTime() + ".txt");
        Files.readString(missing);
    }

    static void withdraw(double amount, double balance) throws InsufficientFundsException {
        if (amount > balance) {
            IllegalStateException cause = new IllegalStateException("ledger check failed");
            throw new InsufficientFundsException(
                    "Need " + amount + " but only " + balance + " available", cause);
        }
        System.out.println("Withdrew " + amount + ", remaining " + (balance - amount));
    }

    static void requirePositive(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("must be positive: " + n);
        }
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}

/** Checked custom exception — callers must catch or declare throws. */
class InsufficientFundsException extends Exception {
    InsufficientFundsException(String message, Throwable cause) {
        super(message, cause);
    }
}
