class Solution {
    public List<List<Integer>> func(int ind,int sum, List<Integer> list, List<List<Integer>> ans, int arr[], int target){
            if(sum == target) {
                ans.add(new ArrayList<>(list));
                return ans;
            }
            if(ind >= arr.length || sum > target) return ans;

            sum+=arr[ind];
            list.add(arr[ind]);
            func(ind, sum, list, ans, arr, target);

            sum-=arr[ind];
            list.remove(list.size()-1);
            func(ind+1, sum, list, ans, arr, target);
            return ans;
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        return func(0,0,list,ans,candidates,target);
    }
}