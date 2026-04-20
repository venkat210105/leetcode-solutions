class Solution {
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> graph = new ArrayList<>();
        int n = isConnected.length;

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1 && i != j) {
                    graph.get(i).add(j);
                }
            }
        }

        int c = 0;
        int vis[] = new int[n];
        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                c++;
                dfs(i, vis, graph);
            }
        }

        return c;
    }

    void dfs(int node, int[] visited, List<List<Integer>> graph) {
        visited[node] = 1;
        for (int nei : graph.get(node)) {
            if (visited[nei] == 0) {
                visited[nei]=1;
                dfs(nei, visited, graph);
            }
        }
    }
}