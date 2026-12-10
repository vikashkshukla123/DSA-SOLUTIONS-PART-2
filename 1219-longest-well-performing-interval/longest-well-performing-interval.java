class Solution {
    public int longestWPI(int[] hours) {
        int n = hours.length;
        for(int i = 0; i < n; i++){
            if(hours[i] > 8){
                hours[i] = 1;
            }else{
                hours[i] = -1;
            }
        }
        int ans = 0;
        for(int i = 0; i < n; i++){
            int sum = 0;
            for(int j = i; j < n; j++){
                sum += hours[j];

                if(sum > 0){
                    ans = Math.max(ans,j-i+1);
                }
            }
        }
       


      return ans;  
    }
}