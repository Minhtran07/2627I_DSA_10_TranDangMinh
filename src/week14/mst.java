package week14;
import java.io.*;
import java.util.*;

class Result {

    static class Edge implements Comparable<Edge> {
        int node;
        int weight;

        Edge(int node, int weight) {
            this.node = node;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    public static int prims(int n, List<List<Integer>> edges, int start) {
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> e : edges) {
            int u = e.get(0);
            int v = e.get(1);
            int w = e.get(2);
            adj.get(u).add(new Edge(v, w));
            adj.get(v).add(new Edge(u, w));
        }

        boolean[] visited = new boolean[n + 1];
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        pq.offer(new Edge(start, 0));

        int totalWeight = 0;
        int visitedCount = 0;

        while (!pq.isEmpty() && visitedCount < n) {
            Edge current = pq.poll();
            int u = current.node;

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            totalWeight += current.weight;
            visitedCount++;

            for (Edge neighbor : adj.get(u)) {
                if (!visited[neighbor.node]) {
                    pq.offer(neighbor);
                }
            }
        }

        return totalWeight;
    }
}