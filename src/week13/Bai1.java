package week13;

import java.io.*;
import java.util.*;

public class Bai1 {

    public static int connectedCell(List<List<Integer>> matrix) {
        int rows = matrix.size();
        int cols = matrix.get(0).size();
        int maxRegion = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (matrix.get(r).get(c) == 1) {
                    int size = dfs(matrix, r, c, rows, cols);
                    if (size > maxRegion) {
                        maxRegion = size;
                    }
                }
            }
        }
        return maxRegion;
    }

    private static int dfs(List<List<Integer>> matrix, int r, int c, int rows, int cols) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || matrix.get(r).get(c) == 0) {
            return 0;
        }

        matrix.get(r).set(c, 0);
        int size = 1;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                size += dfs(matrix, r + dr, c + dc, rows, cols);
            }
        }

        return size;
    }

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        List<List<Integer>> matrix = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                row.add(scanner.nextInt());
            }
            matrix.add(row);
        }

        System.out.println(connectedCell(matrix));
        scanner.close();
    }
}