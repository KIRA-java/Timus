package Task_1402;

public class Main {

    public static void main(String[] args) {

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int N = scanner.nextInt();

        long count = 0;

        for (int k = 2; k <= N; k++) {

            long permutations = factorial(N) / factorial(N - k);
            count += permutations;

        }

        System.out.println(count);
        scanner.close();

    }

    private static long factorial(int n) {
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;

        }

        return result;

    }

}
