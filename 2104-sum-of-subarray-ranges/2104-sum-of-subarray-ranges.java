class Solution {
    public long subArrayRanges(int[] nums) {
        Stack<Integer> st=new Stack<>();
        int n=nums.length;
        long maxSum=0;
        long minSum=0;
        

        for(int i=0;i<=nums.length;i++){
            
            while(!st.isEmpty() && (i==n || nums[i]<nums[st.peek()])){
                
                int mid=st.pop();
                int left=st.isEmpty()?-1:st.peek();
                int right=i;
                int leftChoices=mid-left;
                int rightChoices=right-mid;
                minSum+=(long)nums[mid]*leftChoices*rightChoices;
            }
            if(i<n) st.push(i);

        }
        st.clear();
        for(int i=0;i<=nums.length;i++){
            while(!st.isEmpty() && (i==n || nums[i]>nums[st.peek()])){
                int mid=st.pop();
                int left=st.isEmpty()?-1:st.peek();
                int right=i;
                int leftChoices=mid-left;
                int rightChoices=right-mid;
                maxSum+=(long)nums[mid]*leftChoices*rightChoices;
            }
            if(i<n)
            st.push(i);
        }
        return maxSum-minSum;
        
    }
}