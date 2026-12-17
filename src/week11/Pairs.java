package week11;
import java.io.*;
import java.util.*;

public class Pairs {

    static int pairs(int k, int[] arr) {
        Set<Long> set = new HashSet<>(arr.length * 2);
        for (int x : arr) {
            set.add((long) x);
        }
        int count = 0;
        for (int x : arr) {
            if (set.contains((long) x + k)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedInputStream(System.in));
        in.nextToken();
        int n = (int) in.nval;
        in.nextToken();
        int k = (int) in.nval;

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            in.nextToken();
            arr[i] = (int) in.nval;
        }
        System.out.println(pairs(k, arr));
    }
}