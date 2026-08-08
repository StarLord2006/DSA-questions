class Solution {
     List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        ArrayList<Integer> temp=new ArrayList<>();
        rec(k,n,temp,0,1);
        return ans;
    }
    void rec(int k,int n,ArrayList<Integer> temp,int sum,int start){
        if(temp.size()==k){
            if(sum==n){

                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        for(int i=start;i<10;i++){
            temp.add(i);
            rec(k,n,temp,sum+i,i+1);
            temp.remove(temp.size()-1);
        }
        
    }
}