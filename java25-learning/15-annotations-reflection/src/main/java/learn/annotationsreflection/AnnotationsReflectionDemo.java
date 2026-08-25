package learn.annotationsreflection;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/**
 * Project 15 — Annotations and Reflection
 *
 * Concepts covered:
 *   - Declaring and using custom annotations
 *   - Retention / Target meta-annotations
 *   - Reflection: Class, Method, Field, Constructor
 *   - Reading annotations at runtime
 *   - Dynamic method invocation
 *
 * Run:  mvn -pl 15-annotations-reflection exec:java
 */
public class AnnotationsReflectionDemo {

    public static void main(String[] args) throws Exception {
        section("1. Inspect class metadata");
        Class<Service> clazz = Service.class;
        System.out.println("name          = " + clazz.getName());
        System.out.println("simple name   = " + clazz.getSimpleName());
        System.out.println("modifiers     = " + Modifier.toString(clazz.getModifiers()));
        System.out.println("superclass    = " + clazz.getSuperclass().getSimpleName());

        section("2. Fields / constructors / methods");
        for (Field field : clazz.getDeclaredFields()) {
            System.out.println("field: " + field.getName() + " : " + field.getType().getSimpleName());
        }
        for (Constructor<?> ctor : clazz.getDeclaredConstructors()) {
            System.out.println("ctor : " + ctor);
        }
        for (Method method : clazz.getDeclaredMethods()) {
            System.out.println("method: " + method.getName());
        }

        section("3. Read runtime annotations");
        Component component = clazz.getAnnotation(Component.class);
        System.out.println("@Component name = " + component.value());

        Method ping = clazz.getDeclaredMethod("ping");
        Route route = ping.getAnnotation(Route.class);
        System.out.println("@Route path = " + route.path() + " method=" + route.method());

        section("4. Construct and invoke dynamically");
        Constructor<Service> ctor = clazz.getDeclaredConstructor(String.class);
        Service instance = ctor.newInstance("billing");
        Object result = ping.invoke(instance);
        System.out.println("invoke ping() → " + result);

        Field name = clazz.getDeclaredField("name");
        name.setAccessible(true);
        System.out.println("private field name = " + name.get(instance));
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Component {
    String value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Route {
    String path();
    String method() default "GET";
}

@Component("demo-service")
class Service {
    private final String name;

    Service(String name) {
        this.name = name;
    }

    @Route(path = "/ping", method = "GET")
    public String ping() {
        return "pong from " + name;
    }
}
