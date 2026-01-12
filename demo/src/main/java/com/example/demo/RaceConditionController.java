package com.example.demo;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/race")
public class RaceConditionController {

    private final RaceConditionService raceConditionService;

    public RaceConditionController(RaceConditionService raceConditionService) {
        this.raceConditionService = raceConditionService;
    }

    @PostMapping("/run")
    public Map<String, Object> runRace(
            @RequestParam(defaultValue = "40") int threads,
            @RequestParam(defaultValue = "200") int incrementsPerThread) throws InterruptedException {

        raceConditionService.reset();

        int expected = threads * incrementsPerThread;

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        CountDownLatch latch = new CountDownLatch(threads);

        for (int t = 0; t < threads; t++) {
            executor.submit(() -> {
                try {
                    for (int i = 0; i < incrementsPerThread; i++) {
                        raceConditionService.incrementUnsafe();
                    }
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("expected", expected);
        result.put("unsafeCounter", raceConditionService.getUnsafeCounter());
        result.put("note", "Ahora el contador es thread-safe (AtomicInteger), así que unsafeCounter debería ser igual a expected");
        return result;
    }

    @PostMapping("/run-safe")
    public Map<String, Object> runSafe(
            @RequestParam(defaultValue = "40") int threads,
            @RequestParam(defaultValue = "200") int incrementsPerThread) throws InterruptedException {

        raceConditionService.reset();

        int expected = threads * incrementsPerThread;

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        CountDownLatch latch = new CountDownLatch(threads);

        for (int t = 0; t < threads; t++) {
            executor.submit(() -> {
                try {
                    for (int i = 0; i < incrementsPerThread; i++) {
                        raceConditionService.incrementSafe();
                    }
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("expected", expected);
        result.put("safeCounter", raceConditionService.getSafeCounter());
        result.put("note", "Con AtomicInteger no deberías ver diferencias: safeCounter == expected");
        return result;
    }
}
