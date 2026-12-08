class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals,(a,b)->(a[0]-b[0]));
        ArrayList<int [] > ans = new ArrayList<>(); 
        ans.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int end = intervals[i][1];
            int start= intervals[i][0];
            if(ans.get(ans.size()-1)[1]>=start){
                ans.get(ans.size()-1)[1] = Math.max(ans.get(ans.size()-1)[1],end);
            }else{
                ans.add(intervals[i]);
            } 
        }
        int[][] res= new int[ans.size()][2];
        for(int i=0;i<res.length;i++){
            res[i][0]=ans.get(i)[0];
            res[i][1]=ans.get(i)[1];

        }
        return res;
    }
}