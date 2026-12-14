class Solution {
    public String longestPrefix(String s) {
        int [] lps=new int[s.length()];
        int i=0;
        int j=1;
        while(j<s.length()){
            if(s.charAt(j)==s.charAt(i)){
                i++;
                lps[j]=i;
                j++;
            }
            else{
                if(i==0) j++;
                else i=lps[i-1];
            }
        }
        return s.substring(0,lps[lps.length-1]);
    }
}