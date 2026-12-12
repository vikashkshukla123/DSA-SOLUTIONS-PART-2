class Solution {
    public int getMaximumConsecutive(int[] coins) {
        Arrays.sort(coins);
        int canWeMake = 1;
        long maxReach = 0;
        int n = coins.length;
        for(int i = 0; i < n; i++){
            long newNum = coins[i];
            if(newNum <= maxReach){
                maxReach = maxReach + newNum;
                continue;
            }
            if(newNum == maxReach + 1){
                maxReach = maxReach + newNum;
            }
        }

        return (int)maxReach+1;
    
    }
}