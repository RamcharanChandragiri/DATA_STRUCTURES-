class Solution {
    public int[] findOrder(int n, int[][] mat) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<mat.length;i++){
            adj.get(mat[i][1]).add(mat[i][0]);
        }
        int V = adj.size();
        int[] indegree = new int[V];
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < adj.get(i).size(); j++) {
                int x = adj.get(i).get(j);
                indegree[x]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        while (q.isEmpty() == false) {
            int node = q.poll();
            ans.add(node);
            for (int j = 0; j < adj.get(node).size(); j++) {
                int x = adj.get(node).get(j);
                indegree[x]--;
                if (indegree[x] == 0) {
                    q.add(x);
                }
            }
        }
        if(ans.size()!=n) return new int[0];
        int finala[] = new int[ans.size()];
        for(int i:ans){
            finala[i]=ans.get(i);
        }
        return finala;
    }
}