class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] visited=new boolean[isConnected.length];
        int prov=0;
        for(int i=0;i<isConnected.length;i++){
            if(!visited[i]){
                prov++;
                dfsHelp(i,visited,isConnected);
            }
        }
        return prov;
    }
    void dfsHelp(int ele,boolean[] visited,int[][] isConnected){
        visited[ele]=true;
        for(int j=0;j<isConnected.length;j++){
            if(isConnected[ele][j]==1 && !visited[j]){
                dfsHelp(j,visited,isConnected);
            }
        }

    }

}