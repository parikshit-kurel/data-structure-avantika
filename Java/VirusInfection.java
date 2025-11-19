import java.util.*;

public class VirusInfection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int m = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int n = sc.nextInt();
        System.out.println("Enter grid values (0 = healthy, 1 = infected):");

        int[][] grid = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        // Print the matrix after input
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }

        Deque<int[]> queue = new ArrayDeque<>(); // [i, j, time]
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    queue.add(new int[]{i, j, 0});
                }
            }
        }

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int maxTime = 0;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int ci = current[0], cj = current[1], time = current[2];
            maxTime = Math.max(maxTime, time);

            for (int[] dir : directions) {
                int ni = ci + dir[0], nj = cj + dir[1];
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && grid[ni][nj] == 0) {
                    grid[ni][nj] = 1;
                    queue.add(new int[]{ni, nj, time + 1});
                }
            }
        }

        boolean allInfected = true;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    allInfected = false;
                    break;
                }
            }
            if (!allInfected) break;
        }

        System.out.println("Minimum iterations required: " + (allInfected ? maxTime : -1));
        sc.close();
    }
}