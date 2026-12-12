class Solution {
    public int minPatches(int[] nums, int n) {
        int m = nums.length;
        int patchCount = 0;
        long maxReach = 0;
        int i = 0;
        while(i < m){
            int newNum = nums[i];
            if(newNum <= maxReach){
                long newmaxReach = maxReach + newNum;
                maxReach = newmaxReach;
                if(maxReach >= n) break;
                i++;
            }
            else if(newNum == maxReach + 1){
                long newmaxReach = newNum + maxReach;
                maxReach = newmaxReach;
                if(maxReach >= n) break;
                i++;
            }else{
                patchCount++;
                long newToPatch = maxReach + 1;
                long newmaxReach = maxReach + newToPatch;
                maxReach = newmaxReach;
                if(maxReach >= n) break;
            }

        }
        while(maxReach < n){
            patchCount++;
            long newToAdd = maxReach + 1;
            maxReach = maxReach + newToAdd;
        }

        return patchCount;
        
    }
}