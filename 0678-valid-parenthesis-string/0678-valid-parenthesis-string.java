class Solution {
    public boolean checkValidString(String s) {
        int star=0;
        int min=0;
        int max=0;
        Stack<Character> stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                min+=1;
                max+=1;
            }
            else if(ch==')'){
                min-=1;
                max--;
            }
            else{
                min--;
                max++;
            }
            if(max<0)
            {
                return false;
            }
            if(min<0){
                min=0;
            }
        }
        return min==0;

    }
}