class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        Map<Integer,Integer>mp = new HashMap<>();
        for(int i = 0; i < n; i++){
            mp.put(bulbs.get(i),0);
        }


        for(int i = 0; i < n; i++){
            int status = mp.get(bulbs.get(i));
            status = 1 - status;
            mp.put(bulbs.get(i),status);

        }
        List<Integer>ans = new ArrayList<>();
        for(Map.Entry<Integer,Integer>entry : mp.entrySet()){
            int k = entry.getKey();
            int v = entry.getValue();

            if(v == 1){
                ans.add(k);
            }
        }
        Collections.sort(ans);
return ans;
        
    }
}