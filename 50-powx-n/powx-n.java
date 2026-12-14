class Solution {
    public double myPow(double x, int n) {
        long m = n;
        double ans = 1;
        if (m < 0) {
            m = -m;
        }
        while (m > 0) {
            if (m % 2 == 1) {
                ans = ans * x;
                m -= 1;
            } else {
                x *= x;
                m /= 2;
            }
        }
        if (n < 0) {
            return 1 / ans;
        }
        return ans;
    }
}