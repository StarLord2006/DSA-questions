class Solution {
    public int orangesRotting(int[][] grid) {
        int rows=grid.length;
        int cols=grid[0].length;
        int fresh=0;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int minutes=0;
        if(fresh==0) return 0;
        
        while(!q.isEmpty()){
            int size=q.size();
            boolean rottenthismin=false;
            while(size-->0){
                int[] curr=q.poll();
                int r=curr[0];
                int c=curr[1];
                if(r-1>=0 && grid[r-1][c]==1){
                    fresh--;
                    rottenthismin=true;
                    q.offer(new int[]{r-1,c});
                    grid[r-1][c]=2;
                }
                
                if (r + 1 < rows && grid[r + 1][c] == 1) {
                    grid[r + 1][c] = 2;
                    fresh--;
                    rottenthismin = true;
                    q.offer(new int[]{r + 1, c});
                }

                
                if (c - 1 >= 0 && grid[r][c - 1] == 1) {
                    grid[r][c - 1] = 2;
                    fresh--;
                    rottenthismin = true;
                    q.offer(new int[]{r, c - 1});
                }

               
                if (c + 1 < cols && grid[r][c + 1] == 1) {
                    grid[r][c + 1] = 2;
                    fresh--;
                    rottenthismin = true;
                    q.offer(new int[]{r, c + 1});
                }

            }
            if(rottenthismin) minutes++;
        }
        return fresh == 0 ? minutes : -1;
    }
}