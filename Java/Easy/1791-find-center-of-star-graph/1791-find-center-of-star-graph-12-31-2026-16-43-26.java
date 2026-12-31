class Solution {
    public int findCenter(int[][] edges) {
        int[] one= edges[0];
        int[] second = edges[1];
        if(one[0] == second[0] || one[0] == second[1]){
            return one[0];
        }
        return one[1];
    }
}