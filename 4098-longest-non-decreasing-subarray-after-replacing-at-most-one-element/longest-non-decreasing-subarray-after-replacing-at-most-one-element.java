class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[]prefixMax = new int[n];
        int[]suffixMax = new int[n];

        prefixMax[0] = 1;
        suffixMax[n-1] = 1;
        for(int i = 1; i < n; i++){
            if(nums[i] >= nums[i-1]){
                prefixMax[i] = 1 + prefixMax[i-1];
            }else{
                prefixMax[i] = 1;
            }
        }
        for(int i = n-2; i >= 0; i--){
            if(nums[i] <= nums[i+1]){
                suffixMax[i] = 1 + suffixMax[i+1];
            }else{
                suffixMax[i] = 1;
            }
        } 

        int ans = 1;
        for(int i = 0; i < n; i++){
            int ans1 = Math.max(prefixMax[i],suffixMax[i]);
            ans = Math.max(ans,ans1);

            if(i-1 >= 0 && i + 1 < n && nums[i-1] <= nums[i+1]){
                ans = Math.max(ans, 1 + prefixMax[i-1]+suffixMax[i+1]);
            }
            

            if(prefixMax[i] == 1){
                if(i-1 >= 0){
                    ans = Math.max(ans, 1 + prefixMax[i-1]);
                }
            }
            
            if(suffixMax[i] == 1){
                if(i + 1 < n){
                    ans = Math.max(ans,1 + suffixMax[i+1]);
                }
            }

            
        }

        return ans;

        
    }
}