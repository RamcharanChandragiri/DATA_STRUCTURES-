class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
    //    Arrays.sort(buses);
    //    Arrays.sort(passengers);
    //     int i=0;
    //     int j=0;
    //     int ans=0;
    //     int temp=capacity;
    //     while(i<buses.length && temp>0 &&j<passengers.length){
    //         if(passengers[j]<buses[i]){
    //             temp--;
    //             j++;
    //         }
    //         i++;
    //         if(temp==0 && i==buses.length) return passengers[j]-1;
    //     }
    //     return ans;


    Arrays.sort(buses);
    Arrays.sort(passengers);
    int i=0;
    int j=0;
    int ans=0;
    int temp =capacity;
    while(i<buses.length){
        temp=capacity;
        while(j<passengers.length && passengers[j]<=buses[i] && temp>0){
            temp--;
            j++;
        }
        i++;
    }
    if(temp>0){
        ans = buses[buses.length-1];
    }
    else{
        ans=passengers[j-1]-1;
    }
    HashSet<Integer> hs = new HashSet<>();
    for(int v:passengers){
        hs.add(v);
    }
    while(hs.contains(ans)) ans--;
    return ans;
    }
}