class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        int n = stations.length;
        int stationCnt = 0;
        if(stations.length == 0 && target == startFuel) return 0;
        if(stations.length == 0 && target > startFuel) return -1;
        if(stations.length != 0 && startFuel < stations[0][0]) return -1;
        PriorityQueue<Integer>pq = new PriorityQueue<>((a,b) -> b - a);
        int currentPos = startFuel;
        for(int i = 0;  i < n; i++){
            int newStationPos = stations[i][0];
            int stationFuelCapacity = stations[i][1];

            while(currentPos < newStationPos){
                if(!pq.isEmpty()){
                int topFuel = pq.poll();
                currentPos = currentPos + topFuel;
                stationCnt++;
                }else{
                    return -1;
                }
            }

            pq.offer(stationFuelCapacity);
            








        }

        while(currentPos < target){
            if(pq.isEmpty()) return -1;
            currentPos = currentPos + pq.poll();
            stationCnt++;
        }

        return stationCnt;
    }
}