
import java.util.Scanner;

public class primsalgorithm {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        int[][] graph = new int[n][n];
        boolean[] visited = new boolean[n];

        System.out.println("Enter adjacency matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        visited[0] = true;
        int edges = 0;
        int totalCost = 0;

        System.out.println("Minimum Spanning Tree:");

        while (edges < n - 1) {

            int min = Integer.MAX_VALUE;
            int x = -1, y = -1;

            for (int i = 0; i < n; i++) {
                if (visited[i]) {
                    for (int j = 0; j < n; j++) {
                        if (!visited[j] && graph[i][j] != 0 &&
                                graph[i][j] < min) {

                            min = graph[i][j];
                            x = i;
                            y = j;
                        }
                    }
                }
            }

            if (x == -1) {
                System.out.println("Graph is not connected.");
                sc.close();
                return;
            }

            System.out.println(x + " - " + y + " : " + min);

            visited[y] = true;
            totalCost += min;
            edges++;
        }

        System.out.println("Minimum Cost: " + totalCost);

        sc.close();
    }
}
