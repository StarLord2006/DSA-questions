class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);
        ArrayList<Integer> temp=new ArrayList<>();
        rec(nums,0,temp);
        return ans;
    }
    void rec(int[] nums,int idx,List<Integer> temp){
        if(idx==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[idx]);
        rec(nums,idx+1,temp);
        while (idx + 1 < nums.length && nums[idx] == nums[idx + 1]) {
            idx++;
        }
        temp.remove(temp.size()-1);
        rec(nums,idx+1,temp);
    }
}