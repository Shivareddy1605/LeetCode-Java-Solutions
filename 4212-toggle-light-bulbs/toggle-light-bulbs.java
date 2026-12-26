class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        int bulb[]=new int[101];
        for(int i=0;i<bulbs.size();i++){
            bulb[bulbs.get(i)]++;
        }
        for(int i=0;i<bulb.length;i++){
            if(bulb[i]%2==1){
                list.add(i);
            }
        }
        return list;

    }
}