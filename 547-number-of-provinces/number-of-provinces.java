class Solution {
    void dfs2(ArrayList<ArrayList<Integer>> adj,boolean vis[],int start){
        if(vis[start]) return;
        vis[start]= true;
        for(int i:adj.get(start)){
            dfs2(adj,vis,i);
        }
    }

    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<isConnected.length;i++){
            ArrayList<Integer> ans=new ArrayList<>();
            for(int j=0;j<isConnected[0].length;j++){
                if(isConnected[i][j]==1){ ans.add(j);}
            }
            adj.add(ans);
        }
        int count=0;
        boolean vis[] = new boolean[adj.size()];
        for(int i=0;i<adj.size();i++){
            if(vis[i]==false){
                count++;
                dfs2(adj,vis,i);
            }
        }
        
        return count;

    }
}