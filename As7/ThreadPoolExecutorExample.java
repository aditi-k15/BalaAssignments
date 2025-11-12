package As7;

import java.util.concurrent.*;
public class ThreadPoolExecutorExample {
    public static void main(String[] args) throws InterruptedException {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>()
        );
        for (int i = 1; i <= 6; i++) {
            final int taskNum = i;
            executor.submit(() -> {
                System.out.println("Running task " + taskNum + " on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    System.out.println("Task interrupted!");
                }
            });
            System.out.println("After submitting task " + taskNum + ", pool size: " + executor.getPoolSize());
        }
        while (executor.getActiveCount() > 0 || !executor.getQueue().isEmpty()) {
            System.out.println("Active threads: " + executor.getActiveCount());
            Thread.sleep(500);
        }
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("All tasks finished!");
    }
}
