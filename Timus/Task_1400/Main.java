package Timus.Task_1400;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int M = scanner.nextInt();

        int rows = (N + M - 1) / M;
        double minMean = Double.MAX_VALUE;
        int bestStartRow = 0, bestStartCol = 0;

        for (int startRow = 0; startRow < rows; startRow++) {
            for (int startCol = 0; startCol < M; startCol++) {
                if (startRow == rows - 1 && startCol >= (N % M == 0 ? M : N % M)) {
                    continue;
                }

                double totalDist = 0;
                for (int idx = 0; idx < N; idx++) {
                    int row = idx / M, col = idx % M;
                    int vDist = Math.abs(row - startRow);
                    vDist = Math.min(vDist, rows - vDist);
                    int hDist = Math.abs(col - startCol);
                    hDist = Math.min(hDist, M - hDist);
                    totalDist += vDist + hDist;
                }

                double mean = totalDist / N;
                if (mean < minMean) {
                    minMean = mean;
                    bestStartRow = startRow;
                    bestStartCol = startCol;
                }
            }
        }

        System.out.printf("Mean = %.2f\n", minMean);
        for (int idx = 0; idx < N; idx++) {
            if (idx > 0 && idx % M == 0) System.out.println();
            int row = idx / M, col = idx % M;
            int vDist = Math.min(Math.abs(row - bestStartRow), rows - Math.abs(row - bestStartRow));
            int hDist = Math.min(Math.abs(col - bestStartCol), M - Math.abs(col - bestStartCol));
            System.out.print(vDist + hDist);
            if ((idx + 1) % M != 0 && idx < N - 1) System.out.print(" ");
        }
        System.out.println();
        scanner.close();
    }
}