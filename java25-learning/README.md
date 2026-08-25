# Java 25 Learning Projects

Hands-on multi-module curriculum for learning **Java from first principles through JDK 25 (LTS)**.

Each numbered folder is a **standalone Maven project** you can compile and run. Every demo prints labeled sections so you can read the code and the output together.

## Requirements

- **JDK 25+** (`java -version` should show `25`)
- **Maven 3.9+** (3.8+ usually works)

```bash
export JAVA_HOME=/path/to/jdk-25
export PATH="$JAVA_HOME/bin:$PATH"
java -version
```

## Quick start

```bash
cd java25-learning
mvn -q compile

# Run any project:
mvn -pl 01-basics exec:java
mvn -pl 14-java25-features exec:exec   # preview features need a forked JVM

# Or run everything:
chmod +x run-all.sh && ./run-all.sh
```

Compact source file (JEP 512) without Maven:

```bash
java 14-java25-features/CompactHello.java
```

## Learning path

| # | Project | Concepts |
|---|---------|----------|
| 01 | `01-basics` | Primitives, `var`, operators, control flow, methods, `final` |
| 02 | `02-oop` | Classes, encapsulation, inheritance, polymorphism, abstract classes, `equals`/`hashCode` |
| 03 | `03-interfaces-enums` | Interfaces, default/static/private methods, functional interfaces, enums |
| 04 | `04-strings-text` | `String`, `StringBuilder`, text blocks, formatting, code points |
| 05 | `05-arrays-collections` | Arrays, `List`/`Set`/`Map`/`Deque`, sorting, unmodifiable views |
| 06 | `06-generics` | Generic types/methods, bounds, wildcards (PECS), type erasure |
| 07 | `07-exceptions` | Checked/unchecked, multi-catch, try-with-resources, custom exceptions |
| 08 | `08-io-nio` | NIO.2 `Path`/`Files`, read/write, copy/move, directory walk |
| 09 | `09-lambda-streams` | Lambdas, method refs, Stream API, collectors |
| 10 | `10-optional-datetime` | `Optional`, `java.time` (dates, zones, duration, formatting) |
| 11 | `11-concurrency` | Threads, executors, locks, atomics, **virtual threads** |
| 12 | `12-modern-java` | Records, sealed types, pattern matching, switch patterns |
| 13 | `13-jpms-modules` | `module-info.java`, `exports` / encapsulation |
| 14 | `14-java25-features` | **JDK 25 JEPs**: module imports, flexible constructors, scoped values, stable values, structured concurrency, primitive patterns, compact source |
| 15 | `15-annotations-reflection` | Custom annotations, reflection, dynamic invoke |
| 16 | `16-security-crypto` | Digests, AES-GCM, **KDF API (JEP 510)** |

## Java 25 highlights (project 14 + 16)

| JEP | Feature | Status in demos |
|-----|---------|-----------------|
| 511 | Module Import Declarations | Final |
| 512 | Compact Source Files & Instance Main | Final (`CompactHello.java`) |
| 513 | Flexible Constructor Bodies | Final |
| 506 | Scoped Values | Final |
| 502 | Stable Values | Preview (`--enable-preview`) |
| 505 | Structured Concurrency | Preview |
| 507 | Primitive Types in Patterns | Preview |
| 510 | Key Derivation Function API | Final (project 16) |

## Suggested study order

1. Basics → OOP → Interfaces/Enums → Strings → Collections  
2. Generics → Exceptions → I/O → Lambdas/Streams → Optional/DateTime  
3. Concurrency → Modern Java → JPMS  
4. **Java 25 features** → Annotations/Reflection → Security/Crypto  

## Tips

- Read the class-level Javadoc at the top of each `*Demo.java` — it lists every concept in that project.
- Change values and re-run; these demos are meant to be edited.
- Preview features need `--enable-preview` (already configured in `14-java25-features`).
