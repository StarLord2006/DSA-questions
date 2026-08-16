class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length%groupSize!=0){
            return false;
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<hand.length;i++){
            map.put(hand[i],map.getOrDefault(hand[i],0)+1);
        }

        Arrays.sort(hand);
        int c=0;
        for(int i=0;i<hand.length;i++){
            if(map.get(hand[i])==0){
                continue;
            }
            for(int j=0;j<groupSize;j++){
                int num=hand[i]+j;
                if(map.getOrDefault(num, 0) == 0){
                    return false;
                }
                map.put(num,map.get(num)-1);
            }
        }
        return true;
        // PriorityQueue<Integer> pq=new PriorityQueue<>();
        // while(c!=groupSize){

        // }
    }
}