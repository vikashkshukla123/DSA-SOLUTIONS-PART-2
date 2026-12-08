class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[]prefixSum = new long[n];
        prefixSum[0] = nums[0];
        for(int i = 1; i < n; i++){
            prefixSum[i] = nums[i] + prefixSum[i-1];
        }

        int ans = Integer.MAX_VALUE;
        long diff = Long.MAX_VALUE;
        for(int idx = 0; idx < n; idx ++){
            long sum1 = prefixSum[idx];
            long average1 = sum1 / (idx + 1);

            long sum2 = prefixSum[n-1]  - sum1;
            long average2 = (idx == n-1 ? 0 : sum2 / (n - (idx + 1)));

            long newdiff = Math.abs(average1 - average2);

            if(newdiff < diff){
                diff = newdiff;
                ans = idx;
            }
        }

        return ans;
    }
}