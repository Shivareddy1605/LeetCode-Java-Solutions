class Solution {
    public List<List<Integer>> func(int ind, int sum, List<Integer> list, List<List<Integer>> ans, int arr[],
            int target) {
        if (sum == target) {
            ans.add(new ArrayList<>(list));
            return ans;
        }
        if (ind >= arr.length || sum > target) {
            return ans;
        }

        //pick
        sum += arr[ind];
        list.add(arr[ind]);
        func(ind + 1, sum, list, ans, arr, target);

        //not pick
        sum -= arr[ind];
        list.remove(list.size() - 1);
        int low = ind;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] > arr[ind]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        ind = low;
        func(low, sum, list, ans, arr, target);
        return ans;
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(candidates);
        return func(0, 0, list, ans, candidates, target);
    }
}