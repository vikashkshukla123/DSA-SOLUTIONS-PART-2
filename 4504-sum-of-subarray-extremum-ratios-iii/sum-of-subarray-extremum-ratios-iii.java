class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long ans = 0;
        int left = 0;
        while(left < n){
            int right = left;
            long cnt = 0;
            while(right < n && nums[right] == nums[left]){
                cnt++;
                right++;
            }

    
            long totalEle = right - left;
            ans += (totalEle * (totalEle + 1) / 2);
            
            left = right;
        }


return ans;


    }
}