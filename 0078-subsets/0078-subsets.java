class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    ArrayList<Integer> temp=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        rec(nums,0);
        return ans;
    }
    void rec(int[] nums,int n){
        
        if(nums.length==n){
            ans.add(new ArrayList<>(temp));
            return;
        }
        
        rec(nums,n+1);
        temp.add(nums[n]);
        


        rec(nums,n+1);
        temp.remove(temp.size()-1);



    }
}