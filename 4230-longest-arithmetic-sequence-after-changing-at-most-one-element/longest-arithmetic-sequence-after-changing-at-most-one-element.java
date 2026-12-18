class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int ans = 2;
        int len = 2;
        for(int i = 2; i < n; i++){
            if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]){
                len++;
            }else{
                len = 2;
            }

            ans = Math.max(ans, Math.min(n,len+1));
        }

        for(int i = 1; i < n-1; i++){
            int gap = nums[i+1] - nums[i-1];
            if(gap % 2 != 0) continue;
            int cd = gap / 2;
            int ele = nums[i-1] + cd;
            if(ele == nums[i]) continue;
            int l = i-1;
            int left = 1;

            while(l-1 >= 0 && nums[l] - nums[l-1] == cd){
                left++;
                l--;
            }

            int r = i+1;
            int right = 1;

            while(r + 1 < n && nums[r+1] - nums[r] == cd){
                right++;
                r++;
            } 
            ans = Math.max(ans, 1 + left + right);
        }
        return ans;
    }
}