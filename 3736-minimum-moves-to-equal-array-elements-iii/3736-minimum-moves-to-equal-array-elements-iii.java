class Solution {
    public int minMoves(int[] nums) {
        Arrays.sort(nums);
        int moves=0;
        int max=nums[nums.length-1];
        for(int i=0;i<nums.length;i++){
            moves+=max-nums[i];
        }
        return moves;
    }
}