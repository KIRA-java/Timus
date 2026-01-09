package Timus.Task_1523;

import java.util.Scanner;

public class Main {
    static final long MOD = 1000000000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();

        int[] perm = new int[N];
        for (int i = 0; i < N; i++) {
            perm[i] = sc.nextInt();
        }

        // dp[i][j] = количество j-инверсий, заканчивающихся на позиции i
        long[][] dp = new long[N][K + 1];

        // Инициализация: каждая позиция начинает 1-инверсию
        for (int i = 0; i < N; i++) {
            dp[i][1] = 1;
        }

        // Заполняем DP таблицу
        for (int i = 0; i < N; i++) {
            for (int j = 2; j <= K; j++) {
                for (int prev = 0; prev < i; prev++) {
                    if (perm[prev] > perm[i]) {
                        dp[i][j] += dp[prev][j - 1];
                        dp[i][j] %= MOD;
                    }
                }
            }
        }

        // Подсчитываем результат
        long result = 0;
        for (int i = 0; i < N; i++) {
            result += dp[i][K];
            result %= MOD;
        }

        System.out.println(result);
        sc.close();
    }
}
