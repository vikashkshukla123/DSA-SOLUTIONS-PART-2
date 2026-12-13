class SeatManager {
    PriorityQueue<Integer>pq;
    int N;

    public SeatManager(int n) {
        pq = new PriorityQueue<>();
        for(int i = 1; i <= n; i++){
            pq.offer(i);
        }

        
    }
    
    public int reserve() {
        int reserved = -1;
        if(!pq.isEmpty()){
            reserved = pq.poll();
        }
        return reserved;
        
    }
    
    public void unreserve(int seatNumber) {
        pq.offer(seatNumber);
        
    }
}

/**
 * Your SeatManager object will be instantiated and called as such:
 * SeatManager obj = new SeatManager(n);
 * int param_1 = obj.reserve();
 * obj.unreserve(seatNumber);
 */