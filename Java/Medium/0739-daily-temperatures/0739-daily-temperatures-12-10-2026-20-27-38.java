class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int n = temperatures.length;
        int[]ans = new int[n];
        for(int i = 0; i< n;i++){
            while(!st.isEmpty() && temperatures[st.peek()]< temperatures[i]){
                int pop = st.pop();
                int diff = i-pop;
                ans[pop]= diff;
            }
            st.push(i);
        }
        return ans;
    }
}