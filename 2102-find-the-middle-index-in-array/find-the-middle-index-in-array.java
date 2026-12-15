class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;
        int []prefixSum = new int[n];
        prefixSum[0] = nums[0];
        for(int i = 1; i < n; i++){
            prefixSum[i] = nums[i] + prefixSum[i-1];
        }

        int ans = -1;
        for(int i = 0; i < n; i++){
            int sum1 = (i > 0 ? prefixSum[i-1] : 0);
            int sum2 = prefixSum[n-1] - prefixSum[i];

            if(sum1 == sum2){
                ans = i;
                break;
            }
        }

        return ans;
    }
}