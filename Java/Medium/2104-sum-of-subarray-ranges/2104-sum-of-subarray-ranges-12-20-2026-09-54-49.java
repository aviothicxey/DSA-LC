class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    private int[] findpse(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] pse = new int[n];
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }
            pse[i] = st.isEmpty() ? -1: st.peek();
            st.push(i);
        }
        return pse;
    }

    private int[] findnse(int[] arr) {
  int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nse = new int[n];
        for (int i = n-1 ; i>= 0 ; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            nse[i] = st.isEmpty() ? n: st.peek();
            st.push(i);
        }
        return nse;
        }

    private int[] findnge(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[n];

        for(int i = n -1 ; i >= 0 ;i--){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]) st.pop();
            nge[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return nge;
    }

    private int[] findpge(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] pge = new int[n];

        for(int i = 0 ; i < n ; i++){
            while(!st.isEmpty() && arr[st.peek()]< arr[i])st.pop();

            pge[i] = st.isEmpty()? -1 : st.peek();
            st.push(i);
        }
        return pge;
    }

    private long sumMin(int[] arr){
        int n = arr.length;
        int[] nse = findnse(arr);
        int[] pse = findpse(arr);

        long total = 0 ;

        for(int i = 0 ; i < n ; i++){
            long left = i - pse[i];
            long right = nse[i] - i;

            total = total + (long)arr[i] * left * right ;
        }
        return total;
    }

    private long sumMax(int[] arr){
        int n = arr.length;
        int[] nge = findnge(arr);
        int[] pge = findpge(arr);

        long total = 0;
       

        for(int i = 0 ; i < n ; i++){
            long left = i - pge[i];
            long right = nge[i] - i;

            total = total + (long) arr[i] * left * right ; 
        }
        return total;
    }
}