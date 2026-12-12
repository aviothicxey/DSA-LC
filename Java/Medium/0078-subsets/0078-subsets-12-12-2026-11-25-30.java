class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        rec(nums , ans , 0,new ArrayList<>() );
        return ans;
    }
    void rec(int[] nums , List<List<Integer>> ans , int index , List<Integer> curr){
        if(index >= nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[index]);
        rec(nums , ans , index+1 , curr);
        curr.remove(curr.size()-1);
        rec(nums , ans , index+1 , curr);
    }
}