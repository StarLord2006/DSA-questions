class Solution {
    List<String> ans=new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        Stack<Integer> st=new Stack();
        StringBuilder sb=new StringBuilder();
        int open=0;
        int close=0;
        rec(n,sb,open,close);
        return ans;
        
    }
    void rec(int n,StringBuilder sb,int open,int close){
        if(n*2==sb.length() && open==close){
            ans.add(sb.toString());
            return;
        }
        if(open<n){
            sb.append('(');
        rec(n,sb,open+1,close);
        sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(')');
            rec(n,sb,open,close+1);
        sb.deleteCharAt(sb.length()-1);

        }
        
    }
}