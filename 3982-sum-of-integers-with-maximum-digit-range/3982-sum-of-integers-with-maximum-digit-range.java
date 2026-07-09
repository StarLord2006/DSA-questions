class Solution {
    public int maxDigitRange(int[] nums) {

        int[] digitRange = new int[nums.length];
        int diffMax = Integer.MIN_VALUE;
        int sum = 0;

        for(int i = 0; i < nums.length; i++){

            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            int temp = nums[i];

            if(temp == 0){
                min = 0;
                max = 0;
            }

            while(temp > 0){
                int dig = temp % 10;
                max = Math.max(max, dig);
                min = Math.min(min, dig);
                temp /= 10;
            }

            digitRange[i] = max - min;
            diffMax = Math.max(diffMax, digitRange[i]);
        }

        for(int i = 0; i < nums.length; i++){
            if(digitRange[i] == diffMax){
                sum += nums[i];
            }
        }

        return sum;
    }
}