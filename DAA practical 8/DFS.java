public class DFS {

    static int[][] graph = {
            {0, 1, 1, 0, 0},
            {1, 0, 0, 1, 0},
            {1, 0, 0, 1, 1},
            {0, 1, 1, 0, 1},
            {0, 0, 1, 1, 0}
    };

    static boolean[] visited = new boolean[5];

    static void dfs(int vertex) {

        visited[vertex] = true;
        System.out.print(vertex + " ");

        for (int i = 0; i < 5; i++) {
            if (graph[vertex][i] == 1 && !visited[i]) {
                dfs(i);
            }
        }
    }

    public static void main(String[] args) {

        System.out.print("DFS Traversal: ");
        dfs(0);
    }
}