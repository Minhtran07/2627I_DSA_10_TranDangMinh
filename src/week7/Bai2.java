package week7;
import java.util.List;
import java.util.PriorityQueue;

public class Bai2 {

    public static int cookies(int k, List<Integer> A) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(A);
        int operations = 0;

        while (minHeap.peek() < k) {
            if (minHeap.size() < 2) {
                return -1;
            }

            int firstLeast = minHeap.poll();
            int secondLeast = minHeap.poll();
            int newCookie = firstLeast + 2 * secondLeast;

            minHeap.add(newCookie);
            operations++;
        }

        return operations;
    }
}