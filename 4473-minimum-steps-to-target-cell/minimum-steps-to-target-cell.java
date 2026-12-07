class Solution {
    int [][]dist = {{-1,0},{0,1},{1,0},{0,-1}};
    public int minStepsToTarget(int[][] grid, int[] target) {
        int n = grid.length;
        int m = grid[0].length;

        boolean visited[][] = new boolean[n][m];
        Queue<int[]>pq = new ArrayDeque<>();
        pq.add(target);
        visited[target[0]][target[1]] = true;
        int steps = 0;
        while(!pq.isEmpty()){
            int sz = pq.size();
            for(int i = 0; i < sz; i++){
            int []curr = pq.poll();


            int row = curr[0];
            int col = curr[1];

            for(int k  = 0; k < 4; k++){
                if((grid[row][col] & (1 << k)) == 0) continue;
                int newr = row + dist[k][0];
                int newc = col + dist[k][1];

                if(newr < 0 || newc < 0 || newr >= n || newc >= m){
                    return steps + 1;
                }

                if(!visited[newr][newc] && grid[newr][newc] != 0) {

                        pq.add(new int[]{newr, newc});
                        visited[newr][newc] = true;
                    }


                
            }

            }


            steps++;
        }
        return -1;
    }
}