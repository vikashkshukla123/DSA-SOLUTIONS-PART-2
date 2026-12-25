class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long ans = 0;
        int []charLastSeen = new int[26];
        for(int i = 0; i < 26; i++){
            charLastSeen[i] = -1;
        }
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            int idx = ch - 'a';

            int idxVal = charLastSeen[idx];

            long startingPoints = i - idxVal;
            long endingPoints = n - i;


            ans += (startingPoints * endingPoints);
            charLastSeen[idx] = i;
        }
        return ans;
        
    }
}