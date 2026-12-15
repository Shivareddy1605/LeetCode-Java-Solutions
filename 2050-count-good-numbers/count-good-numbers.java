class Solution {
    long mod = 1000000007;

    public long myPow(long x, long n) {
        long ans = 1;
        while (n > 0) {
            if (n % 2 == 1) {
                ans = (ans*x) % mod;
                n -= 1;
            } else {
                x = (x*x) % mod;
                n /= 2;
            }
        }
        return ans;
    }

    public int countGoodNumbers(long n) {
        long even = (n+1)/2;
        long odd = n/2;
        return (int)((myPow(5,even)*myPow(4,odd)) % mod);
    }
}