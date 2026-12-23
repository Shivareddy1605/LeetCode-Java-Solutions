class Solution {
    public long appealSum(String s) {
        long sum = 0;
        int arr[] = new int[26];
        Arrays.fill(arr, -1);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            long cont = (long) (i - arr[c - 'a']) * (s.length() - i);
            sum += cont;
            arr[c - 'a'] = i;
        }
        return sum;
    }
}