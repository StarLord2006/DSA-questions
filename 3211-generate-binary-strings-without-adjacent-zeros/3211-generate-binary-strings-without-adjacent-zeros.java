class Solution {
    List<String> ans=new ArrayList<>();
    public List<String> validStrings(int n) {
        StringBuilder sb=new StringBuilder();
        rec(n,sb);
        return ans;
    }
    void rec(int n,StringBuilder sb){
        if(sb.length()==n){
            ans.add(sb.toString());
            return;
        }
        sb.append('1');
        rec(n,sb);
        sb.deleteCharAt(sb.length()-1);
        if(sb.length()==0 || sb.charAt(sb.length()-1)!='0'){
            sb.append('0');
            rec(n,sb);
            sb.deleteCharAt(sb.length()-1);
        }

    }
}