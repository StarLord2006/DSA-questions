class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++)
            adj.add(new ArrayList<>());

        for (int[] pre : prerequisites) {
            adj.get(pre[1]).add(pre[0]);
        }
        boolean[] vis = new boolean[numCourses];
        boolean[] pathVis = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {

            if (!vis[i]) {

                if (dfs(i, vis, pathVis, adj))
                    return false;
            }
        }

        return true;

    }

    boolean dfs(int node,
            boolean[] vis,
            boolean[] pathVis,
            ArrayList<ArrayList<Integer>> adj) {

        vis[node] = true;
        pathVis[node] = true;

        for (int neigh : adj.get(node)) {

            if (!vis[neigh]) {
                if (dfs(neigh, vis, pathVis, adj))
                    return true;
            } else if (pathVis[neigh]) {
                return true;
            }
        }

        pathVis[node] = false;

        return false;
    }

}