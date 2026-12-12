class Solution {
    public int[] finalPrices(int[] prices) {
        ArrayList<Integer> al = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        for(int i=prices.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()>prices[i]){
                st.pop();
            }
            if(st.isEmpty()) al.add(0,prices[i]);
            else al.add(0,prices[i]-st.peek());
            st.push(prices[i]);
        }
        int[] res = new int[al.size()];
        for(int i=0;i<al.size();i++){
            res[i]=al.get(i);
        }
        return res;
    }
}