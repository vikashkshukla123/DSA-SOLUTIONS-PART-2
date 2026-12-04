class Solution {
    public boolean isPossible(int[] target) {
        int n = target.length;
        PriorityQueue<Integer>pq = new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;
        for(int i = 0; i < n; i++){
             sum += target[i];
             pq.offer(target[i]);
        }
       
        while(!pq.isEmpty()){
             int maxi = pq.poll();
             long remaining = sum - maxi;

             if(maxi == 1 || remaining == 1) return true;
             if(remaining == 0 || remaining > maxi) return false;

             long nextMaxi = (long)(maxi % remaining);

             if(nextMaxi == 0) return false;

             sum = remaining + nextMaxi;
             pq.offer((int)nextMaxi);

            }
        return true;
    }
}