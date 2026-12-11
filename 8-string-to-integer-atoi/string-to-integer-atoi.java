class Solution {
    public int myAtoi(String s) {
        StringBuilder sb = new StringBuilder(s.trim());
        boolean sign = true;
        long ans = 0;
        for (int i = 0; i < sb.length(); i++) {
            char c = sb.charAt(i);
            if (i == 0 && (c == '-' || c == '+')) {
                if (c == '-') {
                    sign = false;
                }
                continue;
            }
            if (c <= '9' && c >= '0') {
                ans = ans * 10 + c - '0';
            } else {
                break;
            }
            if (sign && ans > (1L << 31) - 1)
                return Integer.MAX_VALUE;

            if (!sign && ans > 1L << 31)
                return Integer.MIN_VALUE;
        }

        return sign ? (int) ans : (int) -ans;

    }
}