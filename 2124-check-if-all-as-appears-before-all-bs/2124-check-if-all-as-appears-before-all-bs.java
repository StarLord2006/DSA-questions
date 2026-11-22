class Solution {
    public boolean checkString(String s) {
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)=='a'){
                for(int j=i;j>=0;j--){
                    if(s.charAt(j)=='b'){
                        return false;
                    }
                }

            }
        }
        return true;
    }
}