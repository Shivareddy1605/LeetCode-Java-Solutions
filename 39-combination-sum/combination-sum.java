class Solution {
    public Set<List<Integer>> func(int ind,int sum, List<Integer> list, Set<List<Integer>> ans, int arr[], int target){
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
        Set<List<Integer>> ans = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        return new ArrayList(func(0,0,list,ans,candidates,target));
    }
}