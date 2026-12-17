package week13;

import java.io.*;
import java.util.*;

class Result1 {

    public static int connectedCell(List<List<Integer>> matrix) {

        int n = matrix.size();
        int m = matrix.get(0).size();

        boolean[][] visited = new boolean[n][m];

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        int maxRegion = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (matrix.get(i).get(j) == 1 && !visited[i][j]) {

                    Queue<int[]> queue = new LinkedList<>();

                    queue.offer(new int[]{i, j});
                    visited[i][j] = true;

                    int count = 0;

                    while (!queue.isEmpty()) {

                        int[] current = queue.poll();

                        int x = current[0];
                        int y = current[1];

                        count++;

                        for (int k = 0; k < 8; k++) {

                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if (nx >= 0 && nx < n &&
                                    ny >= 0 && ny < m &&
                                    matrix.get(nx).get(ny) == 1 &&
                                    !visited[nx][ny]) {

                                visited[nx][ny] = true;
                                queue.offer(new int[]{nx, ny});
                            }
                        }
                    }

                    maxRegion = Math.max(maxRegion, count);
                }
            }
        }

        return maxRegion;
    }
}

public class w13_tailop_25021889 {
    public static void main(String[] args) throws IOException {

        BufferedReader bufferedReader =
                new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());
        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            String[] row = bufferedReader.readLine().trim().split("\\s+");

            List<Integer> list = new ArrayList<>();

            for (int j = 0; j < m; j++) {
                list.add(Integer.parseInt(row[j]));
            }

            matrix.add(list);
        }

        int result = Result1.connectedCell(matrix);

        System.out.println(result);

        bufferedReader.close();
    }
}