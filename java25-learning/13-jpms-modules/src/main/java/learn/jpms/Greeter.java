package learn.jpms;

/** Public API type — safe to export. */
public class Greeter {
    public String hello(String name) {
        return "Hello, " + name + "!";
    }
}
