class Solution {
    int calc(int num){
        int sum = 0;
        while(num != 0){
            int val = num % 10;
            sum += val;
            num = num / 10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        Map<Integer,List<Integer>>mp = new HashMap<>();
        for(int i = 0; i < n; i++){
            int sum = calc(nums[i]);
            mp.putIfAbsent(sum,new ArrayList<>());
            mp.get(sum).add(i);
        }
        long ans = 0;
        for(Map.Entry<Integer,List<Integer>>ls : mp.entrySet()){
            int sum = ls.getKey();
            List<Integer>idx = ls.getValue();
            int m = idx.size();
            int j = 0;
            for(int i = 0; i < m; i++){
                while(j < m && idx.get(j) - idx.get(i) < d){
                    j++;
                }
                ans += (m - j);
                
            }

        }
        return ans;


    }
}