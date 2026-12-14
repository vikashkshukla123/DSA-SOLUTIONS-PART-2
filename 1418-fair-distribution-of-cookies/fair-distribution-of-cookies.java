class Solution {
    int ans = Integer.MAX_VALUE;
    void solve(int idx, int[]cookies, int []cookiesDistribution, int k){
        int n = cookies.length;
        if(idx >= n){
            int maxi = Integer.MIN_VALUE;
            for(int i = 0; i < k; i++){
                maxi = Math.max(maxi,cookiesDistribution[i]);
            }
            ans = Math.min(ans,maxi);
            return;
        }
        for(int child = 0; child < k; child++){
            int i = child;
            int cookie = cookies[idx];
            cookiesDistribution[i] += cookie;

            solve(idx + 1,cookies, cookiesDistribution,k);
            cookiesDistribution[i] -= cookie;
        }

        return;
    }
    public int distributeCookies(int[] cookies, int k) {
        int n = cookies.length;
        int cookiesDistribution[] = new int[k];
        for(int i = 0; i < k; i++){
            cookiesDistribution[i] = 0;
        }


        solve(0,cookies, cookiesDistribution, k);
        return ans;


        
    }
}