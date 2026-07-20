class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int[] ans=new int[2];
        int len=row*col;
        int[] arr=new int[len];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[grid[i][j]-1]+=1;
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                ans[1]=i+1;
            }
            if(arr[i]>1){
                ans[0]=i+1;
            }
        }
        return ans;
    }
}