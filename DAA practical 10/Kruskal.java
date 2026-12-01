
import java.util.Scanner;
import java.util.Arrays;

public class Kruskal {

    static int[] parent;

    static int find(int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent[i]);
    }

    static void union(int x, int y) {
        parent[find(x)] = find(y);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        int[][] edges = new int[e][3];

        System.out.println("Enter edges (source destination weight):");

        for (int i = 0; i < e; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
            edges[i][2] = sc.nextInt();
        }

        Arrays.sort(edges, (a, b) -> a[2] - b[2]);

        parent = new int[v];

        for (int i = 0; i < v; i++) {
            parent[i] = i;
        }

        int cost = 0;
        int count = 0;

        System.out.println("Minimum Spanning Tree:");

        for (int i = 0; i < e && count < v - 1; i++) {

            int u = edges[i][0];
            int w = edges[i][1];
            int weight = edges[i][2];

            if (find(u) != find(w)) {
                union(u, w);

                System.out.println(u + " - " + w + " : " + weight);

                cost += weight;
                count++;
            }
        }

        if (count != v - 1) {
            System.out.println("Graph is not connected.");
        } else {
            System.out.println("Minimum Cost: " + cost);
        }

        sc.close();
    }
}
