class Solution {
    public int minOperations(int[] nums) {
        int result =0;
        int n = nums.length;
        Stack<Integer> st = new Stack<>();

        for(int i : nums){

            while(!st.empty() && i<st.peek()){
            st.pop();
            }

            if(i == 0) continue;

            if(st.empty() || i> st.peek()){
                st.push(i);
                result ++;
            }

        }
        
        return result;
    }
}