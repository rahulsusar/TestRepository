package learn.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Project 11 — Concurrency (classic + virtual threads)
 *
 * Concepts covered:
 *   - Thread / Runnable
 *   - ExecutorService and Future
 *   - Synchronization, ReentrantLock, AtomicInteger
 *   - Virtual threads (Java 21+, cheap to create in bulk)
 *   - Parallel-friendly patterns with try-with-resources Executors
 *
 * Run:  mvn -pl 11-concurrency exec:java
 */
public class ConcurrencyDemo {

    public static void main(String[] args) throws Exception {
        section("1. Basic Thread");
        Thread t = new Thread(() -> System.out.println("hello from " + Thread.currentThread()),
                "demo-thread");
        t.start();
        t.join();

        section("2. ExecutorService + Future");
        try (ExecutorService pool = Executors.newFixedThreadPool(2)) {
            Future<Integer> future = pool.submit(() -> {
                TimeUnit.MILLISECONDS.sleep(50);
                return 6 * 7;
            });
            System.out.println("answer = " + future.get());
        }

        section("3. Race condition vs AtomicInteger");
        Counter unsafe = new Counter();
        AtomicInteger safe = new AtomicInteger();
        try (ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<?>> futures = new ArrayList<>();
            for (int i = 0; i < 1_000; i++) {
                futures.add(pool.submit(() -> {
                    unsafe.increment();
                    safe.incrementAndGet();
                }));
            }
            for (Future<?> f : futures) {
                f.get();
            }
        }
        System.out.println("unsafe counter (may be < 1000) = " + unsafe.get());
        System.out.println("atomic counter (always 1000)   = " + safe.get());

        section("4. ReentrantLock");
        BankAccount account = new BankAccount(100);
        try (ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor()) {
            Callable<Void> deposit = () -> { account.deposit(20); return null; };
            Callable<Void> withdraw = () -> { account.withdraw(30); return null; };
            pool.invokeAll(List.of(deposit, withdraw, deposit));
        }
        System.out.println("balance = " + account.getBalance());

        section("5. Virtual threads — many lightweight tasks");
        long started = System.currentTimeMillis();
        try (ExecutorService virtual = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<String>> jobs = new ArrayList<>();
            for (int i = 0; i < 5_000; i++) {
                int id = i;
                jobs.add(virtual.submit(() -> {
                    TimeUnit.MILLISECONDS.sleep(10); // virtual threads don't block platform threads
                    return "ok-" + id;
                }));
            }
            int done = 0;
            for (Future<String> job : jobs) {
                job.get();
                done++;
            }
            System.out.println("completed " + done + " virtual tasks in "
                    + (System.currentTimeMillis() - started) + " ms");
        }

        section("6. Thread info");
        Thread vt = Thread.ofVirtual().name("my-virtual").unstarted(() -> {});
        System.out.println("isVirtual? " + vt.isVirtual());
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}

class Counter {
    private int value;

    // Intentionally unsynchronized to demonstrate a race
    void increment() { value++; }

    int get() { return value; }
}

class BankAccount {
    private int balance;
    private final ReentrantLock lock = new ReentrantLock();

    BankAccount(int balance) { this.balance = balance; }

    void deposit(int amount) {
        lock.lock();
        try {
            balance += amount;
        } finally {
            lock.unlock();
        }
    }

    void withdraw(int amount) {
        lock.lock();
        try {
            balance -= amount;
        } finally {
            lock.unlock();
        }
    }

    int getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }
}
