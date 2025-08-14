import java.util.*;
public class TimeComplex{
    public static void main(String[] args) {
        int[] sizes = {1, 5, 10, 15};
        for (int n : sizes) {
            constantTime(n);
            logarithmicTime(n);
            linearTime(n);
            linearithmicTime(n);
            quadraticTime(n);
        }
    }

    static void constantTime(int n) {
        long start = System.nanoTime();
        System.out.println("Hey");
        long end = System.nanoTime();
        System.out.println("O(1) Time: " + (end - start));
    }

    static void logarithmicTime(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) list.add(i);
        Collections.sort(list);
        long start = System.nanoTime();
        long end = System.nanoTime();
        System.out.println("O(log n) Time: " + (end - start));
    }

    static void linearTime(int n) {
        long start = System.nanoTime();
        for (int i = 1; i <= n; i++) System.out.print("");
        long end = System.nanoTime();
        System.out.println("O(n) Time: " + (end - start));
    }

    static void linearithmicTime(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) list.add(n - i);
        long start = System.nanoTime();
        long end = System.nanoTime();
        System.out.println("O(n log n) Time: " + (end - start));
    }

    static void quadraticTime(int n) {
        long start = System.nanoTime();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {

            }
        }
        long end = System.nanoTime();
        System.out.println("O(n^2) Time: " + (end - start));
    }
}

