package As7;

import java.util.*;
class DataLoader extends Thread {
    int[] data;
    public void run() {
        System.out.println("DataLoader started...");
        try {
            Thread.sleep(2000);
            Random random = new Random();
            data = new int[10];
            for (int i = 0; i < data.length; i++) {
                data[i] = random.nextInt(100) + 1;
            }
            System.out.println("DataLoader completed: " + Arrays.toString(data));
        } catch (InterruptedException e) {
            System.out.println("DataLoader interrupted!");
        }
    }
}
class DataProcessor extends Thread {
    DataLoader loader;
    int[] processed;
    DataProcessor(DataLoader loader) {
        this.loader = loader;
    }
    public void run() {
        try {
            System.out.println("DataProcessor waiting for DataLoader...");
            loader.join();
            processed = new int[loader.data.length];
            for (int i = 0; i < loader.data.length; i++) {
                processed[i] = loader.data[i] * 2;
            }
            Thread.sleep(1000);
            System.out.println("DataProcessor completed: " + Arrays.toString(processed));
        } catch (InterruptedException e) {
            System.out.println("DataProcessor interrupted!");
        }
    }
}
class DataSaver extends Thread {
    DataProcessor processor;
    DataSaver(DataProcessor processor) {
        this.processor = processor;
    }
    public void run() {
        try {
            System.out.println("DataSaver waiting for DataProcessor...");
            processor.join();
            int sum = 0;
            for (int n : processor.processed) {
                sum += n;
            }
            double avg = (double) sum / processor.processed.length;
            System.out.println("DataSaver completed. Sum = " + sum + ", Avg = " + avg);
        } catch (InterruptedException e) {
            System.out.println("DataSaver interrupted!");
        }
    }
}
public class ThreadJoinExample {
    public static void main(String[] args) throws InterruptedException {
        DataLoader loader = new DataLoader();
        DataProcessor processor = new DataProcessor(loader);
        DataSaver saver = new DataSaver(processor);
        System.out.println("Main thread starting all threads...");
        loader.start();
        processor.start();
        saver.start();
        saver.join();
        System.out.println("All threads completed. Main thread ends.");
    }
}

