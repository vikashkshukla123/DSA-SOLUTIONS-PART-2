class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        for(int i = 0; i < n; i++){
            if(nums[i] < 0){
                nums[i] = -1 * nums[i];
            }
        }
        long ans = 1;
        Arrays.sort(nums);
        ans = ans * nums[n-1] * nums[n-2] * (int)Math.pow(10,5);

        return ans;

        
        
        
    }
}