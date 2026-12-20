class Solution {
    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        int m = queries.length;
        int ans [] = new int[m];
        int evenSum = 0;
        int oddSum = 0;
        for(int i = 0;i < n; i++){
            if(nums[i] % 2 == 0){
                evenSum += nums[i];
            }else{
                oddSum += nums[i];
            }
        }
        for(int i = 0; i < m; i++){
            int []query = queries[i];
            int ele = query[0];
            int idx = query[1];

            if(nums[idx] % 2 != 0){
                nums[idx] = nums[idx] + ele;
                if(nums[idx] % 2 == 0){
                    evenSum += nums[idx];
                }
            }else{
                evenSum -= nums[idx];
                nums[idx] = nums[idx] + ele;
                if(nums[idx] % 2 == 0){
                    evenSum += nums[idx];
                }
            }
            ans[i] = evenSum;
        }

return ans;
    }
}