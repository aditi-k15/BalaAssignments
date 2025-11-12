package As8;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;
class BoundedBuffer<T> {
    private final Queue<T> queue = new ArrayDeque<>();
    private final int capacity;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();
    public BoundedBuffer(int capacity) {
        this.capacity = capacity;
    }
    public void put(T item) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                System.out.println(Thread.currentThread().getName() + " waiting to PUT...");
                if (!notFull.await(2, TimeUnit.SECONDS)) {
                    System.out.println(Thread.currentThread().getName() + " timeout while putting.");
                    return;
                }
            }
            queue.add(item);
            System.out.println(Thread.currentThread().getName() + " produced: " + item);
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }
    public T take() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                System.out.println(Thread.currentThread().getName() + " waiting to TAKE...");
                if (!notEmpty.await(2, TimeUnit.SECONDS)) {
                    System.out.println(Thread.currentThread().getName() + " timeout while taking.");
                    return null;
                }
            }
            T item = queue.remove();
            System.out.println(Thread.currentThread().getName() + " consumed: " + item);
            notFull.signal();
            return item;
        } finally {
            lock.unlock();
        }
    }
}
public class ProducerConsumerLock {
    public static void main(String[] args) throws InterruptedException {
        BoundedBuffer<Integer> buffer = new BoundedBuffer<>(3);
        ExecutorService exec = Executors.newFixedThreadPool(4);
        Runnable producer = () -> {
            try {
                for (int i = 0; i < 5; i++) {
                    buffer.put(i);
                    TimeUnit.MILLISECONDS.sleep(300);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
        Runnable consumer = () -> {
            try {
                for (int i = 0; i < 5; i++) {
                    buffer.take();
                    TimeUnit.MILLISECONDS.sleep(400);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
        exec.submit(producer);
        exec.submit(producer);
        exec.submit(consumer);
        exec.submit(consumer);
        exec.shutdown();
        exec.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Producer-Consumer demo complete.");
    }
}

