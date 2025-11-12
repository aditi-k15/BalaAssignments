package As8;

import java.util.concurrent.*;

public class RaceCountDownLatch {
    public static void main(String[] args) throws InterruptedException {
        int runners = 4;
        CountDownLatch latch = new CountDownLatch(runners);
        ExecutorService exec = Executors.newFixedThreadPool(5);
        exec.submit(() -> {
            System.out.println("Race started! Waiting for all runners...");
            try {
                latch.await();
                System.out.println("ALL RUNNERS FINISHED! Race complete!");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        for (int i = 1; i <= runners; i++) {
            final int id = i;
            exec.submit(() -> {
                System.out.println("Runner " + id + " running...");
                try {
                    TimeUnit.MILLISECONDS.sleep((long) (1000 + Math.random() * 3000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                latch.countDown();
                System.out.println("Runner " + id + " FINISHED! Remaining: " + latch.getCount());
            });
            TimeUnit.MILLISECONDS.sleep(200);
        }
        exec.shutdown();
        exec.awaitTermination(10, TimeUnit.SECONDS);
    }
}

