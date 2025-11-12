package As8;

import java.util.concurrent.*;

public class GameCyclicBarrier {
    public static void main(String[] args) throws InterruptedException {
        CyclicBarrier barrier = new CyclicBarrier(3,
                () -> System.out.println("ALL PLAYERS READY! Game starting..."));
        ExecutorService exec = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 3; i++) {
            final int player = i;
            exec.submit(() -> {
                try {
                    System.out.println("Player " + player + " loading game...");
                    TimeUnit.MILLISECONDS.sleep((long) (1000 + Math.random() * 2000));
                    System.out.println("Player " + player + " LOADED, waiting for others...");
                    barrier.await();
                    // Round 1 playing
                    System.out.println("Player " + player + " playing Round 1...");
                    TimeUnit.MILLISECONDS.sleep(1500);
                    System.out.println("Player " + player + " finished Round 1, waiting...");
                    barrier.await();
                    System.out.println("Player " + player + " playing Round 2...");
                    TimeUnit.MILLISECONDS.sleep(1000);
                    System.out.println("Player " + player + " completed!");
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
            TimeUnit.MILLISECONDS.sleep(300);
        }
        exec.shutdown();
        exec.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Game finished!");
    }
}

