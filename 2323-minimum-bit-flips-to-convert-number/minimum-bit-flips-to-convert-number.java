class Solution {
    public int countSetBits(int num){
        int count=0;
        while(num!=0){
            num=num & num-1;
            count++;
        }
        return count;
    }
    public int minBitFlips(int start, int goal) {
        if(start==goal){
            return 0;
        }
        return countSetBits(start^goal);
    }
}