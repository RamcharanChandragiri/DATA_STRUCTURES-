class Solution {
    int [][]dp;
    int find(int nums[][],int m,int n,int i,int j){
        
        if(i>=m || j>=n) return 0;
        if(nums[i][j]==1) return 0;
        if(i==m-1 && j==n-1) return 1;
        if(dp[i][j]!=-1) return dp[i][j];
        int down = find(nums,m,n,i+1,j);
        int right = find(nums,m,n,i,j+1);
        return dp[i][j]=down+right;
    }
    public int uniquePathsWithObstacles(int[][] nums) {
        dp = new int[nums.length][nums[0].length];
        int m = nums.length;
        int n = nums[0].length;
        for(int[] row :dp){
            Arrays.fill(row,-1);
        }
        return find(nums,m,n,0,0);

    }
}