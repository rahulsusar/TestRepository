package learn.ionio;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Stream;

/**
 * Project 08 — I/O and NIO.2
 *
 * Concepts covered:
 *   - Path / Paths / Files (NIO.2 — preferred modern API)
 *   - Reading and writing text files
 *   - Creating directories, copying, moving, deleting
 *   - Directory listing
 *   - try-with-resources for file streams
 *
 * Run:  mvn -pl 08-io-nio exec:java
 */
public class IoNioDemo {

    public static void main(String[] args) throws IOException {
        Path work = Path.of(System.getProperty("java.io.tmpdir"), "java25-io-demo");
        Files.createDirectories(work);
        System.out.println("work dir = " + work.toAbsolutePath());

        section("1. Write and read a text file");
        Path notes = work.resolve("notes.txt");
        Files.writeString(notes, "Hello NIO.2\nLine two\n", StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        String content = Files.readString(notes);
        System.out.println("content:\n" + content);

        section("2. Append with BufferedWriter");
        try (BufferedWriter writer = Files.newBufferedWriter(notes, StandardCharsets.UTF_8,
                StandardOpenOption.APPEND)) {
            writer.write("Appended line");
            writer.newLine();
        }
        List<String> lines = Files.readAllLines(notes);
        lines.forEach(line -> System.out.println("• " + line));

        section("3. Copy / move / size / exists");
        Path copy = work.resolve("notes-copy.txt");
        Files.copy(notes, copy, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("copied exists? " + Files.exists(copy));
        System.out.println("size bytes    = " + Files.size(copy));

        Path moved = work.resolve("notes-moved.txt");
        Files.move(copy, moved, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("moved to " + moved.getFileName());

        section("4. List directory");
        Path nested = work.resolve("nested");
        Files.createDirectories(nested);
        Files.writeString(nested.resolve("a.txt"), "a");
        Files.writeString(nested.resolve("b.txt"), "b");

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(work)) {
            for (Path p : stream) {
                System.out.println("entry: " + p.getFileName()
                        + (Files.isDirectory(p) ? " [dir]" : " [file]"));
            }
        }

        section("5. Walk with Files.list / walk");
        try (Stream<Path> paths = Files.walk(work)) {
            paths.filter(Files::isRegularFile)
                    .forEach(p -> System.out.println("file: " + work.relativize(p)));
        }

        section("6. Cleanup");
        // Best-effort cleanup for the demo
        try (Stream<Path> paths = Files.walk(work)) {
            paths.sorted((a, b) -> b.compareTo(a)) // delete children first
                    .forEach(p -> {
                        try {
                            Files.deleteIfExists(p);
                        } catch (IOException e) {
                            System.out.println("skip delete: " + p);
                        }
                    });
        }
        System.out.println("cleaned up");
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
