class Solution {
    List<List<String>> ans=new ArrayList<>();
    public List<List<String>> partition(String s) {

        List<String> temp=new ArrayList<>();
        rec(s,0,temp);
        return ans;
    }
    void rec(String s,int idx,List<String> temp){
        if(idx==s.length()){
            
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int j=idx;j<s.length();j++){
            if(isPal(idx,j,s)){
                temp.add(s.substring(idx,j+1));
                rec(s,j+1,temp);
                temp.remove(temp.size()-1);

            }
        }
        
    }
    boolean isPal(int left,int right,String s){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)) {

            return false;
            }
            left++;
            right--;
        }
        return true;
    }
}