class Solution {
    public class pair implements Comparable<pair>{
        int node;
        long dis;
        public pair(int node,long dis){
            this.node=node;
            this.dis=dis;
        }
        public int compareTo(pair p){
            return Long.compare(this.dis,p.dis);
        }
    }
    public int countPaths(int n, int[][] roads) {
        long mod=1000000007;
        PriorityQueue<pair>pq=new PriorityQueue<>();
        pq.add(new pair(0,0));
        long []dis=new long[n];
        for(int i=0;i<n;i++){
            dis[i]=Long.MAX_VALUE;
        }
        dis[0]=0;
        List<List<pair>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<roads.length;i++){
            int u=roads[i][0];
            int v=roads[i][1];
            int time=roads[i][2];
            adj.get(u).add(new pair(v,time));
            adj.get(v).add(new pair(u,time));
        }
       
        long []ways=new long[n];
        ways[0]=1;
       
       
        while(pq.size()>0){
           pair top=pq.remove();
           
           if(dis[top.node]<top.dis)continue;
           for(pair p:adj.get(top.node)){
            long dist=p.dis+top.dis;
            if(dist<dis[p.node]){
                pq.add(new pair(p.node,dist));
                dis[p.node]=dist;
                ways[p.node]=ways[top.node];
            }
            else if(dist==dis[p.node]){
                ways[p.node]=(ways[p.node]+ways[top.node])%mod;
            }
           }
        }
        return (int)ways[n-1];
    }
}