class Solution {
    int cnt = 0;
    int [][]dir = {{-1,0},{1,0},{0,-1},{0,1}};
    void solve(int r1, int c1, int r2, int c2, int zeroCnt, int [][]grid,boolean[][]visited){
        if(r1 < 0 || r1 >= grid.length || c1 < 0 || c1 >= grid[0].length || grid[r1][c1] == -1 || visited[r1][c1]){
            return;
        }
        if(r1 == r2 && c1 == c2 && zeroCnt  == 0){
            cnt++;
        }
        visited[r1][c1] = true;
        if(grid[r1][c1] == 0) {
        zeroCnt--;
       }

        
    
        

        for(int i = 0; i < 4; i++){
            int newr = r1 + dir[i][0];
            int newc = c1 + dir[i][1];

            solve(newr,newc,r2,c2,zeroCnt ,grid,visited);

        }
        visited[r1][c1] = false;
        if(grid[r1][c1] == 0){
            zeroCnt++;
        }

    }
    public int uniquePathsIII(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int startingRow = 0;
        int startingCol = 0;
        int endingRow = 0;
        int endingCol = 0;
        int zeroCnt = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1){
                    startingRow = i;
                    startingCol = j;
                }else if(grid[i][j] == 2){
                    endingRow = i;
                    endingCol = j;
                }else if(grid[i][j] == 0){
                    zeroCnt++;
                }
            }
        }
        boolean [][]visited = new boolean[n][m];
        for(boolean []arr : visited){
            Arrays.fill(arr,false);

        }
        solve(startingRow, startingCol, endingRow, endingCol, zeroCnt, grid,visited);
        return cnt;


        
    }
}