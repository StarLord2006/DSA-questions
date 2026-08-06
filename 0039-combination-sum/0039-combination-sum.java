class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] cand, int target) {
        List<Integer> temp=new ArrayList<>();
        rec(cand,0,target,temp);
        return ans;
    }
    void rec(int[] cand,int idx,int target,List<Integer> temp){
        
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        } 
        if(idx == cand.length) return;
        if(target<0) return; 
        temp.add(cand[idx]);
        
        rec(cand,idx,target-cand[idx],temp);
        temp.remove(temp.size()-1);
        rec(cand,idx+1,target,temp);

    }
}