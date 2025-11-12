package As8;

import java.util.concurrent.*;

public class ParkingLotSemaphore {
    public static void main(String[] args) throws InterruptedException {
        Semaphore parking = new Semaphore(3); // 3 spaces
        ExecutorService exec = Executors.newFixedThreadPool(6);
        for (int i = 1; i <= 6; i++) {
            final int carId = i;
            exec.submit(() -> {
                try {
                    System.out.println("Car " + carId + " arriving...");
                    parking.acquire();
                    System.out.println("Car " + carId + " PARKED (spaces left: " + parking.availablePermits() + ")");
                    TimeUnit.MILLISECONDS.sleep(2000);
                    System.out.println("Car " + carId + " leaving...");
                    parking.release();
                    System.out.println("Car " + carId + " LEFT (spaces now: " + parking.availablePermits() + ")");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            TimeUnit.MILLISECONDS.sleep(300);
        }
        exec.shutdown();
        exec.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Parking Lot demo complete.");
    }
}

