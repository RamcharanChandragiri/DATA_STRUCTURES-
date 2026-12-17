class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new LinkedList<>();
        int count=0;
        for(int i=0;i<tickets.length;i++){
            q.add(i);

        }while(!q.isEmpty()){
            int idx = q.poll();
            tickets[idx]-=1;
            if(tickets[idx]>0) q.add(idx);
            count++;
            if(idx==k && tickets[idx]==0) return count;
            }
            return count;
    }
       
    }

