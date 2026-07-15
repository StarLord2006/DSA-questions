class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] flight : flights) {
            adj.get(flight[0]).add(new int[]{flight[1], flight[2]});
        }

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, src, 0}); // {stops, node, cost}

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int stops = curr[0];
            int node = curr[1];
            int cost = curr[2];

            if (stops > k)
                continue;

            for (int[] neigh : adj.get(node)) {

                int next = neigh[0];
                int price = neigh[1];

                if (cost + price < dist[next]) {
                    dist[next] = cost + price;
                    q.offer(new int[]{stops + 1, next, dist[next]});
                }
            }
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}