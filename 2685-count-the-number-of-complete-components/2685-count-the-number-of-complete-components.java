class Solution {
    int vertices;
    int degreeSum;
    public int countCompleteComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        boolean[] visited = new boolean[n];
        int ans = 0;
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            list.get(edges[i][0]).add(edges[i][1]);
            list.get(edges[i][1]).add(edges[i][0]);
            
        }
        for(int i=0;i<n;i++){
            if(!visited[i]){
                vertices=0;
                degreeSum=0;
                dfs(i,visited,list);
                int edgeCount=degreeSum/2;
                int actual=((vertices)*(vertices-1))/2;
                if(actual==edgeCount){
                    ans++;
                    
                }

            }
        }
        return ans;
    }
    void dfs(int ele, boolean[] visited,ArrayList<ArrayList<Integer>> list){
        if(!visited[ele]){
            visited[ele]=true;
            vertices++;
                degreeSum+=list.get(ele).size();
            for(int j=0;j<list.get(ele).size();j++){
                if(!visited[list.get(ele).get(j)]){

                    dfs(list.get(ele).get(j),visited,list);
                }
            }
        }
    }
}