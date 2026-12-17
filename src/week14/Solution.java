package week14;
import java.io.*;
import java.util.*;

public class Solution {

    static class Edge implements Comparable<Edge> {
        int u, v, w;

        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }

        @Override
        public int compareTo(Edge other) {
            if (this.w != other.w) {
                return Integer.compare(this.w, other.w);
            }
            return Integer.compare(this.u + this.v + this.w, other.u + other.v + other.w);
        }
    }

    static class DSU {
        int[] parent;

        DSU(int n) {
            parent = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                parent[i] = i;
            }
        }

        int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]);
        }

        boolean union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
                return true;
            }
            return false;
        }
    }

    public static int kruskals(int gNodes, List<Integer> gFrom, List<Integer> gTo, List<Integer> gWeight) {
        int m = gFrom.size();
        List<Edge> edges = new ArrayList<>(m);

        for (int i = 0; i < m; i++) {
            edges.add(new Edge(gFrom.get(i), gTo.get(i), gWeight.get(i)));
        }

        Collections.sort(edges);

        DSU dsu = new DSU(gNodes);
        int totalWeight = 0;
        int edgesUsed = 0;

        for (Edge edge : edges) {
            if (dsu.union(edge.u, edge.v)) {
                totalWeight += edge.w;
                edgesUsed++;
                if (edgesUsed == gNodes - 1) {
                    break;
                }
            }
        }

        return totalWeight;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int gNodes = sc.nextInt();
        int gEdges = sc.nextInt();

        List<Integer> gFrom = new ArrayList<>();
        List<Integer> gTo = new ArrayList<>();
        List<Integer> gWeight = new ArrayList<>();

        for (int i = 0; i < gEdges; i++) {
            gFrom.add(sc.nextInt());
            gTo.add(sc.nextInt());
            gWeight.add(sc.nextInt());
        }

        System.out.println(kruskals(gNodes, gFrom, gTo, gWeight));
        sc.close();
    }
}