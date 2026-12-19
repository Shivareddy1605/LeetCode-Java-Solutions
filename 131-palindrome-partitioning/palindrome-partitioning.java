class Solution {
    public boolean checkPal(String s, int left, int right) {
        while (left <= right) {
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }

    public List<List<String>> func(int index, String s, List<String> list, List<List<String>> ans) {
        if (index == s.length()) {
            ans.add(new ArrayList<>(list));
            return ans;
        }
        for (int i = index; i < s.length(); i++) {
            if (checkPal(s, index, i)) {
                list.add(s.substring(index, i + 1));
                func(i + 1, s, list, ans);
                list.remove(list.size() - 1);
            }
        }
        return ans;
    }

    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> list = new ArrayList<>();
        return func(0, s, list, ans);
    }
}