class Solution {
    public boolean canConvertString(String s, String t, int k) {
        int n = s.length();
        int m = t.length();

        if(n != m) return false;
        int i = 0;
        Map<Integer,Integer>mp = new HashMap<>();
        while(i < n){
            if(s.charAt(i) == t.charAt(i)){
                i++;
                continue;
            }

            int dist = (t.charAt(i) - s.charAt(i) + 26) % 26;
            int newDist = dist + mp.getOrDefault(dist,0)*26;
            if(newDist > k) return false;

             mp.put(dist, mp.getOrDefault(dist, 0) + 1);
             i++;


            
        }

        return true;
        
    }
}