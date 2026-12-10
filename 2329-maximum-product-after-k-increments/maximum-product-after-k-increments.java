class Solution {
    int mod = 1000000007;
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        for(int num : nums){
            pq.offer(num);
        }
        while(k > 0){
            if(!pq.isEmpty()){
                int val = pq.poll();
                val = val + 1;
                pq.offer(val);
            }
            k--;
        }

       long ans = 1;
       while(!pq.isEmpty()){
           int val = pq.poll();
           ans = (ans * val) % mod;
       }
    return (int)ans;



    }
}