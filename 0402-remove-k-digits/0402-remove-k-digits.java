class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st=new Stack<>();
       
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<num.length();i++){
            while(!st.isEmpty() && st.peek()>num.charAt(i)-'0' && k>0){
                st.pop();
                k--;
            }
            st.push(num.charAt(i)-'0');
        }
        while (k > 0) {
            st.pop();
            k--;
        }
        
       
        for(int digit:st){
            ans.append(digit);

        }
        int i=0;
        while(i < ans.length() && ans.charAt(i) == '0') {
            i++;
        }

        
        if(i == ans.length()) {
            return "0";
        }
        return ans.substring(i);
    }
}