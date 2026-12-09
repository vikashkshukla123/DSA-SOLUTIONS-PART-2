class Solution {
    boolean matched(String sb, String sub,Map<Character,Set<Character>> mp){
        int n = sb.length();
        int i = 0;
        while(i < n){
            if(sb.charAt(i) == sub.charAt(i)){
                i++;
                continue;
            }else{
                Set<Character>st = mp.get(sub.charAt(i));
                if(st == null) return false;

                if(st.contains(sb.charAt(i))){
                    i++;
                }else{
                    return false;
                }
            }
        }

        return true;
    }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = mappings.length;
        Map<Character,Set<Character>>mp = new HashMap<>();
        for(int i = 0; i < n; i++){
            char ch = mappings[i][0];
            char replacement = mappings[i][1];
            mp.computeIfAbsent(ch, k->new HashSet<>()).add(replacement);
        }
        int m = sub.length();
        int k = s.length();

        int left = 0;
        int right = 0;
        StringBuilder sb = new StringBuilder();
        while(right < k){
            sb.append(s.charAt(right));

            while(left < k && right - left + 1 > m){
                sb.delete(0,1);
                left++;
            }

            if(right - left + 1 == m && matched(sb.toString(),sub,mp)){
                return true;
            }
            right++;

        }

        return false;
    }
}