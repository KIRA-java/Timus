package Timus.Task_1401;

import java.util.Scanner;

public class Main {
    private static int[][] board;
    private static int tileCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int x = scanner.nextInt();
        int y = scanner.nextInt();

        int size = 1 << n; // 2^n
        board = new int[size][size];

        if ((size * size - 1) % 3 != 0) {
            System.out.println(-1);
            scanner.close();
            return;
        }

        board[x - 1][y - 1] = -1;

        fill(0, 0, size, x - 1, y - 1);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (j > 0) System.out.print(" ");
                System.out.print(board[i][j]);
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void fill(int row, int col, int size, int emptyRow, int emptyCol) {
        if (size == 1) return;

        int half = size / 2;
        int tileNum = ++tileCount;

        int nextEmptyRow = emptyRow;
        int nextEmptyCol = emptyCol;

        // Top-left quadrant
        if (!(emptyRow < row + half && emptyCol < col + half)) {
            board[row + half - 1][col + half - 1] = tileNum;
            nextEmptyRow = row + half - 1;
            nextEmptyCol = col + half - 1;
        }
        fill(row, col, half, nextEmptyRow, nextEmptyCol);

        nextEmptyRow = emptyRow;
        nextEmptyCol = emptyCol;

        // Top-right quadrant
        if (!(emptyRow < row + half && emptyCol >= col + half)) {
            board[row + half - 1][col + half] = tileNum;
            nextEmptyRow = row + half - 1;
            nextEmptyCol = col + half;
        }
        fill(row, col + half, half, nextEmptyRow, nextEmptyCol);

        nextEmptyRow = emptyRow;
        nextEmptyCol = emptyCol;

        // Bottom-left quadrant
        if (!(emptyRow >= row + half && emptyCol < col + half)) {
            board[row + half][col + half - 1] = tileNum;
            nextEmptyRow = row + half;
            nextEmptyCol = col + half - 1;
        }
        fill(row + half, col, half, nextEmptyRow, nextEmptyCol);

        nextEmptyRow = emptyRow;
        nextEmptyCol = emptyCol;

        // Bottom-right quadrant
        if (!(emptyRow >= row + half && emptyCol >= col + half)) {
            board[row + half][col + half] = tileNum;
            nextEmptyRow = row + half;
            nextEmptyCol = col + half;
        }
        fill(row + half, col + half, half, nextEmptyRow, nextEmptyCol);
    }
}
