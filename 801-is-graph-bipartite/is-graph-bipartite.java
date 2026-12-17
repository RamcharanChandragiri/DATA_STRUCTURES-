class Solution {
    private boolean dfs(int node, int currColor, int[] color, int[][] graph) {
        color[node] = currColor; 
        for (int neighbor : graph[node]) {
            if (color[neighbor] == 0) {
                if (!dfs(neighbor, -currColor, color, graph)) {
                    return false;
                }
            } else if (color[neighbor] == currColor) {
                return false;
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n]; 
        for (int i = 0; i < n; i++) {
            if (color[i] == 0) {
                if (!dfs(i, 1, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }
}
