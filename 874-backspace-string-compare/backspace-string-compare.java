class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st = new Stack<>();
        Stack<Character> tt = new Stack<>();
        for(int i = 0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(ch == '#')
            {
                if(!st.isEmpty()) st.pop();
            }
            else st.push(ch);
        }
        for(int i = 0;i<t.length();i++)
        {
            char ch = t.charAt(i);
            if(ch == '#')
            {
                if(!tt.isEmpty()) tt.pop();
            }
            else tt.push(ch);
        }
        while(!st.isEmpty()&&!tt.isEmpty())
        {
            if(st.peek() == tt.peek()){
                st.pop();
                tt.pop();
            }
            else return false;
        }
        return st.isEmpty() && tt.isEmpty();
    }
}