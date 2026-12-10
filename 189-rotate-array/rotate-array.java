class Solution {
    public void rotate(int[] nums, int n) {
        int i=0;
        int j=nums.length-1;
        while(i<j){
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            i++;
            j--;
        }
        int k=0;
        int l =(n%nums.length)-1;
        while(k<l){
            int temp2 = nums[k];
            nums[k]=nums[l];
            nums[l]=temp2; 
            k++;
            l--;
        }
        int start=n%nums.length;
        int end = nums.length-1;
        while(start<end){
            int temp3= nums[start];
            nums[start]=nums[end];
            nums[end]=temp3;
            start++;
            end--;
        }
        
    }
}