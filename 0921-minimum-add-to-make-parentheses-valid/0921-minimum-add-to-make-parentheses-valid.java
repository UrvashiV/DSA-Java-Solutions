class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();

        for(int i =0; i<n; i++){
            Character ch = s.charAt(i);
            if(!st.empty() && ch ==')' && st.peek() == '(')
            {
                st.pop();
            }
            else{
                st.push(ch);
            }

        }
       return st.size();
        
    }
}