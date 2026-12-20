class Solution {
    public long subArrayRanges(int[] nums) {
        if(nums.length==1) return 0;
        long sum=0;
        for(int i=0;i<nums.length;i++){
            int max=Integer.MIN_VALUE;
            int min=Integer.MAX_VALUE;
            for(int j=i;j<nums.length;j++){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
                sum+=(long)max-min;
            }
        }
        return sum;
    }
}