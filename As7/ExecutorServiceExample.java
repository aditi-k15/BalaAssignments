package As7;

import java.util.concurrent.*;
import java.util.Random;
public class ExecutorServiceExample {
    public static void simulateTaskProcessing(ExecutorService executor, String type) {
        System.out.println("\n--- " + type + " ---");
        long startTime = System.currentTimeMillis();
        Random random = new Random();
        for (int i = 1; i <= 8; i++) {
            executor.submit(() -> {
                try {
                    int sleepTime = 500 + random.nextInt(1500);
                    Thread.sleep(sleepTime);
                    System.out.println(Thread.currentThread().getName() + " finished in " + sleepTime + "ms");
                } catch (InterruptedException e) {
                    System.out.println("Task interrupted!");
                }
            });
        }
        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            System.out.println("Executor interrupted!");
        }
        long endTime = System.currentTimeMillis();
        System.out.println(type + " total time: " + (endTime - startTime) + "ms");
    }

    public static void main(String[] args) {
        simulateTaskProcessing(Executors.newFixedThreadPool(4), "Fixed Thread Pool");
        simulateTaskProcessing(Executors.newCachedThreadPool(), "Cached Thread Pool");
        simulateTaskProcessing(Executors.newSingleThreadExecutor(), "Single Thread Pool");
    }
}

