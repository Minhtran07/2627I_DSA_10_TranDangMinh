package week11;
import java.io.*;
import java.util.*;

public class MissingNumbers {

    static final int METHOD = 1;

    static List<Integer> byHashTable(int[] a, int[] b) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : b) cnt.merge(x, 1, Integer::sum);
        for (int x : a) cnt.merge(x, -1, Integer::sum);

        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : cnt.entrySet()) {
            if (e.getValue() > 0) res.add(e.getKey());
        }
        Collections.sort(res);
        return res;
    }

    static List<Integer> bySorting(int[] a, int[] b) {
        int[] sa = a.clone();
        int[] sb = b.clone();
        Arrays.sort(sa);
        Arrays.sort(sb);

        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
        while (j < sb.length) {
            if (i < sa.length && sa[i] == sb[j]) {
                i++;
                j++;
            } else if (i < sa.length && sa[i] < sb[j]) {
                i++;
            } else {
                if (res.isEmpty() || res.get(res.size() - 1) != sb[j]) {
                    res.add(sb[j]);
                }
                j++;
            }
        }
        return res;
    }

    static List<Integer> byCountingSort(int[] a, int[] b) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int x : b) {
            if (x < min) min = x;
            if (x > max) max = x;
        }
        int[] cnt = new int[max - min + 1];
        for (int x : b) cnt[x - min]++;
        for (int x : a) {
            if (x >= min && x <= max) cnt[x - min]--;
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < cnt.length; i++) {
            if (cnt[i] > 0) res.add(i + min);
        }
        return res;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedInputStream(System.in));

        in.nextToken();
        int n = (int) in.nval;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            in.nextToken();
            a[i] = (int) in.nval;
        }

        in.nextToken();
        int m = (int) in.nval;
        int[] b = new int[m];
        for (int i = 0; i < m; i++) {
            in.nextToken();
            b[i] = (int) in.nval;
        }

        List<Integer> res;
        switch (METHOD) {
            case 2:  res = bySorting(a, b);       break;
            case 3:  res = byCountingSort(a, b);  break;
            default: res = byHashTable(a, b);     break;
        }

        StringBuilder sb = new StringBuilder();
        for (int x : res) sb.append(x).append(' ');
        System.out.println(sb.toString().trim());
    }
}