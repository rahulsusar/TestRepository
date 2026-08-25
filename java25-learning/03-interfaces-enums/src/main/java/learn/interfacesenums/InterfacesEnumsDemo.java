package learn.interfacesenums;

/**
 * Project 03 — Interfaces and Enums
 *
 * Concepts covered:
 *   - Interfaces (contract), multiple inheritance of type
 *   - default / static / private interface methods
 *   - Functional interfaces (single abstract method)
 *   - Enums with fields, methods, and switch
 *   - Enum implementing an interface
 *
 * Run:  mvn -pl 03-interfaces-enums exec:java
 */
public class InterfacesEnumsDemo {

    public static void main(String[] args) {
        section("1. Interfaces and implementations");
        Payment card = new CardPayment("****-1234");
        Payment cash = new CashPayment();
        card.pay(49.99);
        cash.pay(12.50);
        Payment.log("payments processed"); // static interface method

        section("2. default methods");
        // default receipt() comes from the interface
        System.out.println(card.receipt(49.99));

        section("3. Functional interface + lambda");
        Discount tenPercent = amount -> amount * 0.90;
        System.out.println("discounted 100 → " + tenPercent.apply(100));

        section("4. Enums");
        for (OrderStatus status : OrderStatus.values()) {
            System.out.printf("%s (terminal=%b) → %s%n",
                    status, status.isTerminal(), status.describe());
        }

        OrderStatus current = OrderStatus.SHIPPED;
        String nextAction = switch (current) {
            case NEW -> "Confirm payment";
            case PAID -> "Prepare warehouse pick";
            case SHIPPED -> "Await delivery confirmation";
            case DELIVERED, CANCELLED -> "No further action";
        };
        System.out.println("Next action for " + current + ": " + nextAction);

        section("5. Enum implementing interface");
        TrafficLight light = TrafficLight.RED;
        System.out.println(light + " means: " + light.action());
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}

interface Payment {
    void pay(double amount); // abstract method (implicitly public)

    /** default methods provide a body — implementors may override. */
    default String receipt(double amount) {
        return formatLine(amount);
    }

    /** static methods belong to the interface type itself. */
    static void log(String msg) {
        System.out.println("[Payment] " + msg);
    }

    /** private methods (Java 9+) help share code inside the interface. */
    private String formatLine(double amount) {
        return "Receipt: $" + String.format("%.2f", amount);
    }
}

class CardPayment implements Payment {
    private final String masked;

    CardPayment(String masked) { this.masked = masked; }

    @Override
    public void pay(double amount) {
        System.out.println("Charging " + amount + " to card " + masked);
    }
}

class CashPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Received cash: " + amount);
    }
}

@FunctionalInterface
interface Discount {
    double apply(double amount);
    // A functional interface may still have default/static methods,
    // but exactly one abstract method.
}

enum OrderStatus {
    NEW(false),
    PAID(false),
    SHIPPED(false),
    DELIVERED(true),
    CANCELLED(true);

    private final boolean terminal;

    OrderStatus(boolean terminal) {
        this.terminal = terminal;
    }

    boolean isTerminal() { return terminal; }

    String describe() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}

interface Signal {
    String action();
}

enum TrafficLight implements Signal {
    RED {
        @Override public String action() { return "Stop"; }
    },
    YELLOW {
        @Override public String action() { return "Caution"; }
    },
    GREEN {
        @Override public String action() { return "Go"; }
    };
}
