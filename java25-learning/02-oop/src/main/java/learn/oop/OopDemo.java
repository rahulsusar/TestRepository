package learn.oop;

/**
 * Project 02 — Object-Oriented Programming
 *
 * Concepts covered:
 *   - Classes, objects, fields, constructors
 *   - Encapsulation (private fields + getters/setters)
 *   - Inheritance (extends) and method overriding
 *   - Polymorphism (subtype + dynamic dispatch)
 *   - Abstraction (abstract classes)
 *   - this / super / instanceof pattern matching
 *   - equals / hashCode / toString
 *
 * Run:  mvn -pl 02-oop exec:java
 */
public class OopDemo {

    public static void main(String[] args) {
        section("1. Objects and encapsulation");
        Animal generic = new Animal("Creature", 1);
        System.out.println(generic);
        generic.setAge(2);
        System.out.println("after setAge: " + generic.getAge());

        section("2. Inheritance and overriding");
        Dog dog = new Dog("Rex", 4, "Labrador");
        Cat cat = new Cat("Mochi", 3);
        System.out.println(dog.speak()); // overridden
        System.out.println(cat.speak());

        section("3. Polymorphism");
        Animal[] pets = {dog, cat, new Animal("Mystery", 5)};
        for (Animal a : pets) {
            // Dynamic dispatch: the runtime type decides which speak() runs
            System.out.println(a.getName() + " → " + a.speak());
        }

        section("4. Abstract classes");
        Shape circle = new Circle(3);
        Shape rect = new Rectangle(4, 5);
        System.out.printf("circle area=%.2f  rect area=%.2f%n", circle.area(), rect.area());

        section("5. instanceof pattern matching");
        describe(dog);
        describe(cat);
        describe("not an animal");

        section("6. equals / hashCode");
        Dog rexCopy = new Dog("Rex", 4, "Labrador");
        System.out.println("dog.equals(rexCopy)? " + dog.equals(rexCopy));
        System.out.println("hashCodes: " + dog.hashCode() + " vs " + rexCopy.hashCode());
    }

    static void describe(Object obj) {
        // Pattern matching for instanceof (no manual cast needed)
        if (obj instanceof Dog d) {
            System.out.println("It's a dog of breed " + d.getBreed());
        } else if (obj instanceof Cat c) {
            System.out.println("It's a cat named " + c.getName());
        } else {
            System.out.println("Not a known pet: " + obj);
        }
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}

/** Concrete base class demonstrating encapsulation. */
class Animal {
    private String name;
    private int age;

    Animal(String name, int age) {
        this.name = name; // this distinguishes field from parameter
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    public void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("age must be >= 0");
        this.age = age;
    }

    public String speak() {
        return "...";
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Animal other)) return false;
        return age == other.age && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode() * 31 + age;
    }
}

class Dog extends Animal {
    private final String breed;

    Dog(String name, int age, String breed) {
        super(name, age); // must call superclass constructor first (classic rule)
        this.breed = breed;
    }

    public String getBreed() { return breed; }

    @Override
    public String speak() {
        return "Woof!";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (!(o instanceof Dog other)) return false;
        return breed.equals(other.breed);
    }

    @Override
    public int hashCode() {
        return super.hashCode() * 31 + breed.hashCode();
    }
}

class Cat extends Animal {
    Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public String speak() {
        return "Meow!";
    }
}

/** Abstract class: cannot be instantiated; subclasses must implement abstract methods. */
abstract class Shape {
    abstract double area();

    public String kind() {
        return getClass().getSimpleName();
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) { this.radius = radius; }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}
