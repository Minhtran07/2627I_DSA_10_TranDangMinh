package week13;

import java.io.*;
import java.util.*;

public class Bai2 {
    public static List<Integer> bfs(int n, int m, List<List<Integer>> edges, int s) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> edge : edges) {
            int u = edge.get(0);
            int v = edge.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] distances = new int[n + 1];
        Arrays.fill(distances, -1);

        Queue<Integer> queue = new LinkedList<>();
        distances[s] = 0;
        queue.add(s);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int neighbor : adj.get(current)) {
                if (distances[neighbor] == -1) {
                    distances[neighbor] = distances[current] + 6;
                    queue.add(neighbor);
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i != s) {
                result.add(distances[i]);
            }
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();

        String firstLine = bufferedReader.readLine();
        if (firstLine == null) {
            return;
        }
        int q = Integer.parseInt(firstLine.trim());

        for (int qItr = 0; qItr < q; qItr++) {
            String[] nm = bufferedReader.readLine().trim().split("\\s+");
            int n = Integer.parseInt(nm[0]);
            int m = Integer.parseInt(nm[1]);

            List<List<Integer>> edges = new ArrayList<>();
            for (int i = 0; i < m; i++) {
                String[] edgeParts = bufferedReader.readLine().trim().split("\\s+");
                List<Integer> edge = new ArrayList<>();
                edge.add(Integer.parseInt(edgeParts[0]));
                edge.add(Integer.parseInt(edgeParts[1]));
                edges.add(edge);
            }

            int s = Integer.parseInt(bufferedReader.readLine().trim());
            List<Integer> result = bfs(n, m, edges, s);

            for (int i = 0; i < result.size(); i++) {
                output.append(result.get(i));
                if (i != result.size() - 1) {
                    output.append(" ");
                }
            }
            output.append("\n");
        }

        System.out.print(output.toString());
        bufferedReader.close();
    }
}