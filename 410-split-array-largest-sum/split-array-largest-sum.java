class Solution {
    public int count(int[] nums, int M){
        int stu=1;
        long pstud=0;
        for(int i=0;i<nums.length;i++){
            if(pstud+nums[i]<=M){
                pstud+=nums[i];
            }else{
                stu++;
                pstud=nums[i];
            }
        }
        return stu;
    }
    public int splitArray(int[] nums, int k) {
        int max=0;
        int sum=0;
        for(int x : nums){
            max=Math.max(max,x);
            sum+=x;
        }
        int low=max;
        int high=sum;
        while(low<=high){
            int mid=(low+high)/2;
            int std=count(nums,mid);
            if(std>k){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return low;
    }
}