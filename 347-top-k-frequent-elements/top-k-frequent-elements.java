class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        ArrayList<Integer> al = new ArrayList<>(hm.keySet());
        al.sort((a,b)->hm.get(b)-hm.get(a));
        for(int i=0;i<k;i++){
            ans[i]=al.get(i);
        }
        return ans;
    }
}