class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int max=0;
        int ans=0;
        int i=0;
        int j=nums.length-1;
        while(i<j){
            ans = nums[i]+nums[j];
            max=Math.max(ans,max);
            i++;
            j--;
        }
        return max;
    }
}