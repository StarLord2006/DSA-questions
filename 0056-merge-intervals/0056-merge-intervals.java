class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        ArrayList<int[]> ans=new ArrayList<>();
      
        int left=0;
        while(left<intervals.length){
            int start=intervals[left][0];
            int end=intervals[left][1];
            
                
                while(left<intervals.length && end>=intervals[left][0]){
                    end=Math.max(end,intervals[left][1]);
                    
                    left++;
                }
                ans.add(new int[]{start,end});


            
            
        }
        int[][] arr = ans.toArray(new int[ans.size()][]);;
        return arr;
    }
}