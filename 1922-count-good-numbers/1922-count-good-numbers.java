class Solution {
    int MOD = 1000000007;

    public int countGoodNumbers(long n) {
        long evenCount = (n+1)/2;
        long oddCount = n/2;

        long evenPower = power(5, evenCount);
        long oddPower = power(4, oddCount);

        return (int)((evenPower * oddPower) % MOD);
    }

    public long power(long base, long exp) {
        if(exp == 0) {
            return 1;
        }

        long half = power(base, exp/2);
        long ans = (half * half) % MOD;

        if(exp % 2 == 0) {
            return ans;
        } else {
            return (base * ans) % MOD;
        }
    }
}