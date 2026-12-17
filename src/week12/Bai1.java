package week12;

import java.io.*;
import java.util.*;

public class Bai1 {

    static long[] dijkstra(int n, int[] head, int[] next, int[] to, int[] weight, int s) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, -1);
        boolean[] done = new boolean[n + 1];

        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        pq.add(new long[]{0, s});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int u = (int) cur[1];
            if (done[u]) {
                continue;
            }
            done[u] = true;
            dist[u] = cur[0];

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (!done[v]) {
                    pq.add(new long[]{cur[0] + weight[e], v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedInputStream(System.in));
        StringBuilder out = new StringBuilder();

        in.nextToken();
        int t = (int) in.nval;

        while (t-- > 0) {
            in.nextToken();
            int n = (int) in.nval;
            in.nextToken();
            int m = (int) in.nval;

            int[] head = new int[n + 1];
            Arrays.fill(head, -1);
            int[] next = new int[2 * m];
            int[] to = new int[2 * m];
            int[] weight = new int[2 * m];
            int cnt = 0;

            for (int i = 0; i < m; i++) {
                in.nextToken();
                int u = (int) in.nval;
                in.nextToken();
                int v = (int) in.nval;
                in.nextToken();
                int w = (int) in.nval;

                to[cnt] = v;
                weight[cnt] = w;
                next[cnt] = head[u];
                head[u] = cnt++;

                to[cnt] = u;
                weight[cnt] = w;
                next[cnt] = head[v];
                head[v] = cnt++;
            }

            in.nextToken();
            int s = (int) in.nval;

            long[] dist = dijkstra(n, head, next, to, weight, s);

            StringBuilder line = new StringBuilder();
            for (int i = 1; i <= n; i++) {
                if (i == s) {
                    continue;
                }
                if (line.length() > 0) {
                    line.append(' ');
                }
                line.append(dist[i]);
            }
            out.append(line).append('\n');
        }
        System.out.print(out);
    }
}