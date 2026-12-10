class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        int[]maxi = new int[n];
        maxi[n-1] = nums[n-1];
        for(int i = n-2; i >= 0; i--){
            maxi[i] = Math.max(nums[i],maxi[i+1]);
        }

        int i = 0;
        int ans = 0;
        while(i < n){
            int ele = nums[i];
            int j = i;
            while(j < n && maxi[j] >= nums[i]){
                ans = Math.max(ans, j - i);
                j++;

            }

            if(j >= n) break;
            i++;

        }

        return ans;
        
    }
}