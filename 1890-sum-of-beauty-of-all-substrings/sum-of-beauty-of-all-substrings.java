class Solution {
    public int maxCount(int[] arr) {
        int max = 0;
        for (int i = 0; i < 26; i++) {
            max = Math.max(arr[i], max);
        }
        return max;
    }

    public int minCount(int[] arr) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < 26; i++) {
            if (arr[i] != 0) {
                min = Math.min(arr[i], min);
            }
        }
        return min;
    }

    public int beautySum(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26];
            for (int j = i; j < s.length(); j++) {
                freq[s.charAt(j) - 'a']++;
                int beauty = maxCount(freq) - minCount(freq);
                if (beauty > 0)
                    total += beauty;
            }
        }
        return total;
    }
}