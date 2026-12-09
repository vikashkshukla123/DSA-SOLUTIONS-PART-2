class Solution {
    int solve(int num){
        int ans = 0;
        while(num != 0){
            int val = num % 10;
            ans = (ans * 10) + val;
            num = num / 10;
        }
        return ans;
    }
    public int findMirrorException(int[] nums) {
        Set<Integer>st = new HashSet<>();
        int n = nums.length;
        for(int i = 0; i < n; i++){
            st.add(nums[i]);
        }
        int ans = -1;
        for(int i = 0; i < n; i++){
            int reverse = solve(nums[i]);
            if(!st.contains(reverse)){
                return nums[i];
            }
        }

        return ans;
    }
}