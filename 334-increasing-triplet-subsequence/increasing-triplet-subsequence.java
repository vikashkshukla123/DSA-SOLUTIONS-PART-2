class Solution {
    public boolean increasingTriplet(int[] nums) {

        int n = nums.length;
        int firstMin = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            if(nums[i] <= firstMin){
                firstMin = nums[i];
            }else if(nums[i] <= secondMin){
                secondMin  =  nums[i];
            }else{
                return true;
            }
        }

        return false;
        
    }
}