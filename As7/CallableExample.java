package As7;

import java.util.concurrent.*;
import java.util.*;
public class CallableExample {
    static class SumTask implements Callable<Integer> {
        int start, end;
        SumTask(int start, int end) {
            this.start = start;
            this.end = end;
        }
        public Integer call() {
            int sum = 0;
            for (int i = start; i <= end; i++) {
                sum += i;
            }
            System.out.println(Thread.currentThread().getName() + " calculated sum = " + sum);
            return sum;
        }
    }

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        List<Callable<Integer>> tasks = List.of(
                new SumTask(1, 100),
                new SumTask(101, 200),
                new SumTask(201, 300),
                new SumTask(301, 400)
        );
        try {
            List<Future<Integer>> results = pool.invokeAll(tasks);
            int factorial = 1;
            for (int i = 1; i <= 10; i++) {
                factorial *= i;
            }
            System.out.println("Main thread factorial(10) = " + factorial);
            System.out.println("Multiplication Table of 5:");
            for (int i = 1; i <= 10; i++) {
                System.out.println("5 x " + i + " = " + (5 * i));
            }
            int total = factorial;
            for (Future<Integer> f : results) {
                total += f.get();
            }
            System.out.println("Grand Total (All sums + factorial) = " + total);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }
}

