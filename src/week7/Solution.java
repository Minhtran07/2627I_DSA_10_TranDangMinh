package week7;
import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            int val = scanner.nextInt();

            if (maxHeap.isEmpty() || val <= maxHeap.peek()) {
                maxHeap.add(val);
            } else {
                minHeap.add(val);
            }

            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.add(maxHeap.poll());
            } else if (minHeap.size() > maxHeap.size()) {
                maxHeap.add(minHeap.poll());
            }

            if (maxHeap.size() == minHeap.size()) {
                double median = (maxHeap.peek() + minHeap.peek()) / 2.0;
                System.out.printf("%.1f\n", median);
            } else {
                double median = (double) maxHeap.peek();
                System.out.printf("%.1f\n", median);
            }
        }
        scanner.close();
    }
}