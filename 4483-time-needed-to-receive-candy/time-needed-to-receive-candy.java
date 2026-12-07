class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;
        numChildren = numChildren + 1;
        while(true){
            int adultRecieve = Math.min(4,numAdults);
            int leftCandiesAfterAdultRecieve = 4 - adultRecieve;
            int childrenRecieve = Math.min(8 + leftCandiesAfterAdultRecieve,numChildren);

            numAdults = numAdults - adultRecieve;
            numChildren = numChildren - childrenRecieve;
            if(numChildren <= 0){
                break;
            }
            time = time + 5;

        }

return time;
        
    }
}