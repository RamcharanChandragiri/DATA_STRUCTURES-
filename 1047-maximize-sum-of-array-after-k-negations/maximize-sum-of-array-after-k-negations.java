class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        // Arrays.sort(nums);
        // int sum=0;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]<0) {
        //         nums[i]=-nums[i];
        //         k--;
        //     }

        // }
        // for(int i:nums){
        //     sum+=i;
        // }
        // return sum;
        Arrays.sort(nums);
        for (int i = 0; i < nums.length && k > 0; i++) {
            if (nums[i] < 0) {
                nums[i] = -nums[i];
                k--;
            }
        }
        if (k % 2 == 1) {
            Arrays.sort(nums);
            nums[0] = -nums[0];
        }
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        return sum;
    }
}