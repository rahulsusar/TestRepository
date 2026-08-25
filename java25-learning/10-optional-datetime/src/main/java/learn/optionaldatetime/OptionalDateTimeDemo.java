package learn.optionaldatetime;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Project 10 — Optional and Date/Time
 *
 * Concepts covered:
 *   - Optional creation and safe unwrapping
 *   - map / flatMap / filter / orElse / orElseGet / orElseThrow
 *   - java.time: LocalDate, LocalTime, LocalDateTime, Instant, ZonedDateTime
 *   - Period / Duration / formatting / parsing
 *
 * Run:  mvn -pl 10-optional-datetime exec:java
 */
public class OptionalDateTimeDemo {

    public static void main(String[] args) {
        section("1. Optional basics");
        Optional<String> present = Optional.of("Java");
        Optional<String> absent = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);

        System.out.println("present.isPresent? " + present.isPresent());
        System.out.println("absent.isEmpty?    " + absent.isEmpty());
        System.out.println("nullable          = " + nullable);

        section("2. Transforming Optional");
        String upper = present.map(String::toUpperCase).orElse("N/A");
        System.out.println("map → " + upper);

        int length = findUser("ada")
                .map(String::length)
                .orElse(0);
        System.out.println("length of ada = " + length);

        String fallback = findUser("missing")
                .orElseGet(() -> "guest"); // lazy supplier
        System.out.println("fallback = " + fallback);

        findUser("ada").ifPresent(name -> System.out.println("hello " + name));

        try {
            findUser("nope").orElseThrow(() -> new IllegalStateException("user missing"));
        } catch (IllegalStateException ex) {
            System.out.println("orElseThrow → " + ex.getMessage());
        }

        section("3. LocalDate / LocalTime / LocalDateTime");
        LocalDate today = LocalDate.now();
        LocalDate liberation = LocalDate.of(1995, 5, 23); // Java birthday-ish
        System.out.println("today = " + today);
        System.out.println("plus 2 weeks = " + today.plusWeeks(2));
        System.out.println("day of week  = " + today.getDayOfWeek());

        LocalTime noon = LocalTime.of(12, 0);
        LocalDateTime meeting = LocalDateTime.of(today, noon);
        System.out.println("meeting = " + meeting);

        section("4. Instant, zones, duration, period");
        Instant start = Instant.now();
        Instant later = start.plusSeconds(90);
        System.out.println("duration 90s = " + Duration.between(start, later));

        ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        ZonedDateTime nyc = tokyo.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("Tokyo = " + tokyo);
        System.out.println("NYC   = " + nyc);

        Period ageOfJava = Period.between(liberation, today);
        System.out.printf("Java age ≈ %d years, %d months%n",
                ageOfJava.getYears(), ageOfJava.getMonths());

        section("5. Formatting and parsing");
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.println("formatted = " + meeting.format(fmt));
        LocalDateTime parsed = LocalDateTime.parse("2026-08-25 17:00", fmt);
        System.out.println("parsed    = " + parsed);
    }

    static Optional<String> findUser(String id) {
        return "ada".equalsIgnoreCase(id) ? Optional.of("Ada") : Optional.empty();
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
