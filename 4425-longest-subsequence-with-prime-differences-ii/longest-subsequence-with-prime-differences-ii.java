class Solution {
    int dp[][];
    int solve(int idx, int prev, int[]nums, int []isPrime){
        int n = nums.length;
        if(idx >= n){
            return 0;
        }
        if(dp[idx][prev + 1] != -1){
            return dp[idx][prev+1];
        }
        int case1 = 0 + solve(idx + 1, prev, nums, isPrime);
        int case2 = Integer.MIN_VALUE;
        if(prev == -1  ||  isPrime[Math.abs(nums[prev] - nums[idx])] == 1){
            case2 = 1 + solve(idx + 1, idx, nums, isPrime);

        }
return dp[idx][prev+1] = Math.max(case1,case2);

    }
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int maxi = 0;
        for(int num : nums){
            maxi = Math.max(maxi,num);
        }
        int []isPrime = new int[maxi + 1];
        for(int i = 0; i <= maxi; i++){
            isPrime[i] = 1;
        }
        isPrime[0] = 0;
        isPrime[1] = 0;
        for(int i = 2; i * i <= maxi; i++){
            if(isPrime[i] == 1){
                for(int j = i * i; j <= maxi; j += i){
                    isPrime[j] = 0;
                }
            }
        }
        dp = new int[n+1][n+1];
        for(int []arr : dp){
            Arrays.fill(arr,-1);
        }
        return solve(0,-1,nums,isPrime);
        
    }
}