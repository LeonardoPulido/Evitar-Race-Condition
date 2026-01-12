package com.example.demo;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

@Service
public class RaceConditionService {

    private final AtomicInteger unsafeCounter = new AtomicInteger(0);
    private final AtomicInteger safeCounter = new AtomicInteger(0);

    public void reset() {
        unsafeCounter.set(0);
        safeCounter.set(0);
    }

    public int getUnsafeCounter() {
        return unsafeCounter.get();
    }

    public int getSafeCounter() {
        return safeCounter.get();
    }

    public void incrementUnsafe() {
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        unsafeCounter.incrementAndGet();
    }

    public void incrementSafe() {
        safeCounter.incrementAndGet();
    }
}
