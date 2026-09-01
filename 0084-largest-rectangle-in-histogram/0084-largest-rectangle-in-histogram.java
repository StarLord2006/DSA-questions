class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st=new Stack<>();
        int max=0;
        for(int i=0;i<=heights.length;i++){
           
            while(!st.isEmpty() && (i==heights.length || heights[st.peek()]>heights[i])){
                int mid=st.pop();
                int left=st.isEmpty()?-1:st.peek();
                int right=i;
                int width=right-left-1;
                max=Math.max(max,width*heights[mid]);

                
            }
            if(i<heights.length){
                st.push(i);
            }


        }
        return max;
    }
}