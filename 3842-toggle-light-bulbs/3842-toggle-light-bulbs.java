class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            if(!map.containsKey(bulbs.get(i))){
                map.put(bulbs.get(i),1);
            }
            else{
                if(map.get(bulbs.get(i))==1){
                    map.put(bulbs.get(i),0);
                }
                else{
                    map.put(bulbs.get(i),1);
                }
            }
        }
        List<Integer> list=new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            int key=entry.getKey();
            int value=entry.getValue();
            if(value==1){
                list.add(key);
            }
        }
        Collections.sort(list);
        return list;
        
    }
}