class Solution {
    public List<List<Integer>> func(int[] nums, int ind, List<List<Integer>> ans, List<Integer> list) {
        if (ind >= nums.length) {
            ans.add(new ArrayList(list));
            return ans;
        }

        list.add(nums[ind]);
        func(nums, ind + 1, ans, list);
        list.remove(list.size() - 1);
        while (ind + 1 < nums.length && nums[ind] == nums[ind+1]) {
            ind++;
        }
        func(nums, ind + 1, ans, list);

        return ans;
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        return func(nums, 0, ans, list);
    }
}