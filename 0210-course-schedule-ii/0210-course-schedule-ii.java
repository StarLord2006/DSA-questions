class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj=new ArrayList<>();
        int[] vis=new int[numCourses];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree=new int[numCourses];
        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
            indegree[prerequisites[i][0]]++;
        }
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.offer(i);

            }
        }
        int idx=0; 
        int[] ans=new int[numCourses];
        while(!q.isEmpty()){
            int curr=q.poll();
            ans[idx++]=curr;
            for(int j:adj.get(curr)){
                indegree[j]--;
                if(indegree[j]==0){
                    q.offer(j);
                }
            }
            

        }
        if (idx != numCourses)
            return new int[0];

        return ans;
        
        
    }
}