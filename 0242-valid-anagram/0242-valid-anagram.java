class Solution {
    public boolean isAnagram(String s, String t) {
        
        if(s.length()!=t.length()) return false;
        int[] arr=new int[26];
        Arrays.fill(arr,0);
        for(char ch:s.toCharArray()){
            arr[ch-'a']+=1;
        }
        for(char ch:t.toCharArray()){
            arr[ch-'a']-=1;
        }
        for(int i:arr){
            if(i!=0){
                return false;
            }
        }
        
      
        return true;
    }
}