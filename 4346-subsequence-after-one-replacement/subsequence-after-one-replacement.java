class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(n > m) return false;
        int []leftSeFirstFreeIdx = new int[n];
        int []rightSeFirstFreeIdx = new int[n];
        for(int i = 0; i < n; i++){
            leftSeFirstFreeIdx[i] = Integer.MAX_VALUE;
        }
        for(int i = 0; i < n; i++){
            rightSeFirstFreeIdx[i] = -1;

        }

        int i = 0;
        int j = 0;
        while(j < n){
            char ch1 = s.charAt(j);
            while(i < m && t.charAt(i) != ch1){
                i++;
            }
            if(i == m) break;

            leftSeFirstFreeIdx[j] = i+1;
            i++;
            j++;

        }

        i = m-1;
        j = n-1;
        while(j >= 0){
            char ch = s.charAt(j);
            while(i >= 0 && t.charAt(i) != ch){
                i--;
            }

            if(i < 0) break;
            rightSeFirstFreeIdx[j] = i-1;
            i--;
            j--; 

        }

        for(int k = 0; k < n; k++){
            char ch = s.charAt(k);
            int leftSideFirstFree = (k > 0 ? leftSeFirstFreeIdx[k-1] : 0);

            int rightSideFirstFree = (k + 1 < n ? rightSeFirstFreeIdx[k+1] : m-1);


            if(leftSideFirstFree <= rightSideFirstFree){
                return true;
            }
        }
 return false;
    }
}