class Solution {
    public List<String> func(String res[], String ans, List<String> list, String digits, int index) {
        if (ans.length() == digits.length()) {
            list.add(ans);
            return list;
        }
        for (int i = 0; i < res[index].length(); i++) {
            func(res, ans + res[index].charAt(i), list, digits, index + 1);
        }

        return list;
    }

    public List<String> letterCombinations(String digits) {
        List<String> list = new ArrayList<>();
        if (digits.isEmpty())
            return list;
        String[] combo = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
        String[] res = new String[digits.length()];
        for (int i = 0; i < res.length; i++) {
            res[i] = combo[digits.charAt(i) - '0'];
        }
        return func(res, "", list, digits, 0);
    }
}