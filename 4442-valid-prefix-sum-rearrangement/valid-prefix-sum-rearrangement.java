class Solution {
    void swap(int a, int b, int[]nums){
        int temp1 = nums[a];
        int temp2 = nums[b];

        nums[a] = temp2;
        nums[b] = temp1;
    }
    public int[] rearrangeArray(int[] nums, long k) {
        long sum = 0;
        int n = nums.length;
        for(int i = 0; i < n; i++){
            sum += nums[i];
            
        }
        if(sum == k) return new int[0];
        Arrays.sort(nums);
        long []prefixSum = new long[n];
        for(int i = 0; i < n; i++){
            prefixSum[i] = nums[i] + (i-1 >= 0 ? prefixSum[i-1] : 0);
            if(prefixSum[i] > k){
                return nums;
            }else if(prefixSum[i] == k){
                if(nums[n-1] != nums[i]){
                    swap(i,n-1,nums);
                    break;
                }else if(nums[0] != nums[n-1]){
                    swap(0,n-1,nums);
                    break;
                }else{
                   return new int[0];
                }
                    
                }


            }



        return nums;

    }
}