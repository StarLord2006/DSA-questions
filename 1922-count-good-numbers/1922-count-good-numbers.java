class Solution {

    long MOD = 1000000007;

    public int countGoodNumbers(long n) {

        long even = (n + 1) / 2;
        long odd = n / 2;

        return (int)((pow(5, even) * pow(4, odd)) % MOD);
    }

    long pow(long x, long n) {

        if (n == 0)
            return 1;

        long half = pow(x, n / 2);

        long ans = (half * half) % MOD;

        if (n % 2 == 1)
            ans = (ans * x) % MOD;

        return ans;
    }
}