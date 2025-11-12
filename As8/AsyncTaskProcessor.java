package As8;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;
public class AsyncTaskProcessor {
    private static String time() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
    }
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        List<CompletableFuture<Void>> tasks = new ArrayList<>();
        System.out.println(time() + " | Main thread started: " + Thread.currentThread().getName());
        for (int i = 1; i <= 5; i++) {
            final int id = i;
            CompletableFuture<Void> future = CompletableFuture
                    .supplyAsync(() -> {
                        int sleep = 1 + new Random().nextInt(3);
                        System.out.println(time() + " | Task " + id + " started (" + sleep + "s) on " + Thread.currentThread().getName());
                        try {
                            TimeUnit.SECONDS.sleep(sleep);
                            if (id == 2 || id == 4) throw new RuntimeException("Simulated error in Task " + id);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        return "Result from Task " + id;
                    }, pool).thenApply(result -> result.toUpperCase()).exceptionally(ex -> {
                        System.out.println(time() + " | Task " + id + " failed: " + ex.getMessage());
                        return "DEFAULT RESULT FOR TASK " + id;
                    }).thenAccept(result -> {
                        System.out.println(time() + " | Task " + id + " completed with: " + result);
                    });
            tasks.add(future);
        }
        System.out.println(time() + " | Main thread is not blocked...");
        CompletableFuture<Void> all = CompletableFuture.allOf(tasks.toArray(new CompletableFuture[0]));
        all.join();
        pool.shutdown();
        System.out.println(time() + " | All tasks complete!");
    }
}
