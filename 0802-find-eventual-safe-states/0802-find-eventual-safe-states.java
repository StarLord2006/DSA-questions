class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int[] oD=new int[graph.length];
        Queue<Integer> q=new LinkedList<>();
        
        
        List<List<Integer>> reverse = new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            reverse.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int j:graph[i]){
                reverse.get(j).add(i);
            }
            oD[i]+=graph[i].length;
        }
        
        for(int i=0;i<graph.length;i++){
            if(oD[i]==0) q.offer(i);
        }
        List<Integer> ans=new ArrayList<>();
        while(!q.isEmpty()){
            int curr=q.poll();
            ans.add(curr);
            for(int i:reverse.get(curr)){
                oD[i]--;
                if(oD[i]==0){
                    q.offer(i);
                }
            }
        }
        Collections.sort(ans);
        return ans;



   }
}