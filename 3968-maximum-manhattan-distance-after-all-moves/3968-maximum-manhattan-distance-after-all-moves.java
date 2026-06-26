class Solution {
    public int maxDistance(String moves) {
        int L=0;
        int R=0;
        int U=0;
        int D=0;
        int und=0;
        for(char c: moves.toCharArray()){
            if(c=='L'){
                L+=1;
            }
            else if(c=='R') R+=1;
            else if(c=='U') U+=1;
            else if(c=='D') D+=1;
            else und+=1;
        }
        return (Math.abs(L-R)+Math.abs(U-D)+und);
    }
}