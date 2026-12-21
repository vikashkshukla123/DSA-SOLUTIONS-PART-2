class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n = word.length();
        Map<Character,Integer>mp = new HashMap<>();
        for(int i = 0; i < n; i++){
            char ch = word.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0) + 1);
        }
        int m = chars.length();
        int ans = 0;
        for(int i = 0; i < m; i++){
            int l1 = limits[i];
            int l2 = mp.getOrDefault(chars.charAt(i),0);
            ans += Math.min(l1,l2);
        }
        return ans;
    }
}