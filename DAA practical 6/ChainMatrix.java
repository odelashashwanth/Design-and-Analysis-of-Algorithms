import java.util.Scanner;

public class ChainMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of matrices: ");
        int n = sc.nextInt();

        // p contains dimensions of matrices
        // Matrix A1 = p[0] x p[1]
        // Matrix A2 = p[1] x p[2]
        // ...
        int[] p = new int[n + 1];

        System.out.println("Enter the dimensions:");

        for (int i = 0; i <= n; i++) {
            p[i] = sc.nextInt();
        }

        long startTime = System.nanoTime();

        // dp[i][j] = minimum multiplication cost
        // for multiplying matrices i to j
        long[][] dp = new long[n + 1][n + 1];

        // Chain length
        for (int length = 2; length <= n; length++) {

            for (int i = 1; i <= n - length + 1; i++) {

                int j = i + length - 1;

                dp[i][j] = Long.MAX_VALUE;

                // Try every possible splitting point
                for (int k = i; k < j; k++) {

                    long cost = dp[i][k]
                            + dp[k + 1][j]
                            + (long) p[i - 1] * p[k] * p[j];

                    if (cost < dp[i][j]) {
                        dp[i][j] = cost;
                    }
                }
            }
        }

        long endTime = System.nanoTime();

        System.out.println("Minimum number of scalar multiplications: "
                + dp[1][n]);

        System.out.println("Execution time: "
                + (endTime - startTime) + " nanoseconds");

        sc.close();
    }
}
