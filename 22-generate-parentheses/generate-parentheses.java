class Solution {
    public List<String> func(int n, int openCount, int closeCount, String s, List<String> list) {
        if (closeCount > openCount || openCount > n) {
            return list;
        }
        if (openCount == n && closeCount == n) {
            list.add(s);
            return list;
        }
        func(n, openCount + 1, closeCount, s + '(', list);
        func(n, openCount, closeCount + 1, s + ')', list);
        return list;
    }

    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        return func(n, 0, 0, "", list);
    }
}