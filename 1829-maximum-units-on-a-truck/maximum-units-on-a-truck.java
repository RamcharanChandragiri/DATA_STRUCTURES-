class Solution {
    public int maximumUnits(int[][] nums, int truckSize) {
        Arrays.sort(nums,(a,b)->b[1]-a[1]);
        int ans=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i][0]<truckSize){
                ans+=nums[i][1]*nums[i][0];
                truckSize-=nums[i][0];
            }
            else{
                ans+=truckSize*nums[i][1];

                return ans;
            }
        }
        return ans;
    }
}