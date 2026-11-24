class Solution {
    public int characterReplacement(String s, int k) {
        int left=0;
        int temp=0;
        char ch=s.charAt(0);
        int max=Integer.MIN_VALUE;
        int maxF=0;
        int[] arr=new int[26];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            arr[c-'A']++;
            maxF=Math.max(maxF,arr[c-'A']);
            while(i-left+1-maxF>k){
                arr[s.charAt(left)-'A']--;
                left++;

            }
            
            max=Math.max(max,i-left+1);

        }
        return max;
    }
}