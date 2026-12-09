class Solution {
    static final long mod = 1000000007;
    long power(long a,long b){
        if(b == 0) return 1;
        long solve1 = power(a,b/2);
        long res = (solve1 * solve1) % mod;

        if(b % 2 == 1){
            res = (res * a) % mod;
        }

        return res;
    }
    public int countValidStrings(int n, int k) {
        long ans1 = power(26,k) % mod;
        long ans2 = power(25,n-k) % mod;

        return (int)((ans1 * ans2) % mod);
    
    }
}