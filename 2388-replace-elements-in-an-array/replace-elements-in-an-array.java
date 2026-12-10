class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer,Integer>mp = new HashMap<>();
        for(int i = 0; i < n; i++){
            mp.put(nums[i],i);
        }
        int m = operations.length;
        for(int []operation : operations){
            int prevEle = operation[0];
            int newEle = operation[1];

            int idxPrevEle = mp.getOrDefault(prevEle,0);
            nums[idxPrevEle] = newEle;
            mp.put(newEle, idxPrevEle);
        }

        return nums;
    }
}