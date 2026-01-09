package Timus.Task_1519;

import java.util.Scanner;

public class Main {
    static int N, M;
    static char[][] grid;
    static long result = 0;
    static boolean[][] visited;
    static int totalCells;

    static int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();

        grid = new char[N][M];
        totalCells = 0;

        for (int i = 0; i < N; i++) {
            String line = sc.next();
            for (int j = 0; j < M; j++) {
                grid[i][j] = line.charAt(j);
                if (grid[i][j] == '.') {
                    totalCells++;
                }
            }
        }

        // Попробуем начать с клетки (0,0)
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] == '.') {
                    visited = new boolean[N][M];
                    visited[i][j] = true;
                    dfs(i, j, i, j, 1);
                    visited[i][j] = false;
                    break; // Начинаем только с одной клетки
                }
            }
            if (visited != null) break;
        }

        // Делим на 2 так как каждый цикл считается 2 раза
        // (2 направления обхода: по часовой и против часовой)
        System.out.println(result / 2);
        sc.close();
    }

    static void dfs(int x, int y, int sx, int sy, int count) {
        // Если посетили все клетки и вернулись в начало
        if (count == totalCells) {
            for (int d = 0; d < dirs.length; d++) {
                int nx = x + dirs[d][0];
                int ny = y + dirs[d][1];
                if (nx == sx && ny == sy) {
                    result++;
                    return;
                }
            }
            return;
        }

        for (int d = 0; d < dirs.length; d++) {
            int nx = x + dirs[d][0];
            int ny = y + dirs[d][1];

            if (nx < 0 || nx >= N || ny < 0 || ny >= M) continue;
            if (grid[nx][ny] == '*') continue;
            if (visited[nx][ny]) continue;

            visited[nx][ny] = true;
            dfs(nx, ny, sx, sy, count + 1);
            visited[nx][ny] = false;
        }
    }
}
