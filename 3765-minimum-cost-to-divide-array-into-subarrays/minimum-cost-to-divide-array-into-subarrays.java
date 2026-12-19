class Solution {
    long dp[];
    long solve(int l, long []prefixNums,long []prefixCost, int k){
        int n = prefixNums.length;
        if(l >= n) return 0;
        if(dp[l] != -1){
            return dp[l];
        }
        long ans = Long.MAX_VALUE;
        for(int r = l; r < n; r ++){
            long cost1 = prefixNums[r] * (prefixCost[r] - (l-1 >= 0 ? prefixCost[l-1] : 0));

            long cost2 = k * (prefixCost[n-1] - (l-1 >= 0 ? prefixCost[l-1] : 0));


            ans = Math.min(ans, cost1 + cost2 + solve(r+1,prefixNums,prefixCost,k));
        

  
            
        }

        return dp[l] = ans;

        
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long prefixNums[] = new long[n];
        long prefixCost[] = new long[n];

        prefixNums[0] = nums[0];
        prefixCost[0] = cost[0];

        for(int i = 1; i < n; i++){
            prefixNums[i] = nums[i] + prefixNums[i-1];
            prefixCost[i] = cost[i] + prefixCost[i-1];
        }
        dp = new long[n+1];
        for(int i = 0; i <= n; i++){
            dp[i]  = -1;
        }

        return solve(0,prefixNums,prefixCost,k);
    }
}