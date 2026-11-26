class Solution {
    public boolean canAliceWin(int n) {
        int stan=10;
        boolean temp=true;
        while(n>=0){
            n-=stan;
            if(n<0 && temp){
                return false;
            }
            if(n<0 && !temp){
                return true;
            }
            stan-=1;
            temp=!temp;
        }
        return true;
    }
}