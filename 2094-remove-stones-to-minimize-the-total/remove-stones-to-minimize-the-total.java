class Solution {
    public int minStoneSum(int[] piles, int k) {
        int n = piles.length;
        PriorityQueue<Integer>pq = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        for(int i = 0; i < n; i++){
            pq.offer(piles[i]);
        }

        while(k > 0){
            if(!pq.isEmpty()){
                int ele = pq.poll();
                int newEle = (int)Math.floor((double) ele / 2);
                ele = ele - newEle;
                pq.offer(ele);

            }
            k--;
        }

        int ans = 0;
        while(!pq.isEmpty()){
            ans += pq.poll();
        }
        return ans;
    }
}