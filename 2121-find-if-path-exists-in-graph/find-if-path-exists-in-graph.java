class Solution {
    boolean vis[];
    boolean ans=false;
    void dfs(ArrayList<ArrayList<Integer>> adj,int source,int destination)
    {
        if(vis[source]) return;
        if(source==destination) {
            ans=true; return;
        };
        vis[source]=true;
        for(int i:adj.get(source))
        {
            if(!vis[i])
            {
                dfs(adj,i,destination);
            }
        }
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        vis=new boolean[adj.size()];
        for(int arr[]:edges)
        {
            int u=arr[0];
            int v=arr[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        dfs(adj,source,destination);
        return ans;
    }
}