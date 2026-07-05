class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set=new HashSet<>(wordList);
        if(!set.contains(endWord)) return 0;
        Queue<String> q=new LinkedList<>();
        q.offer(beginWord);
        int level=0;
        while(!q.isEmpty()){
            int size=q.size();
            while(size-->0){
                String curr=q.poll();
                if(curr.equals(endWord)){
                    return level+1;
                }
                char[] arr=curr.toCharArray();
                for(int i=0;i<curr.length();i++){
                    char org=arr[i];
                    for(char j='a';j<='z';j++){
                        arr[i]=j;
                        String next=new String(arr);
                        if(set.contains(next)){
                            q.offer(next);
                            set.remove(next);
                        }
                    }
                    arr[i]=org;
                }
                

            }
            level++;
            
        }
        return 0;
    }
}