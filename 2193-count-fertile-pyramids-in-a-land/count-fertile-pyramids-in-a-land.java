class Solution {
    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int [][]grid1 = new int[n][m];
        int [][]grid2 = new int[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                grid1[i][j] = grid[i][j];
                grid2[i][j] = grid[i][j];
            }
        }
        int ans = 0;
        for(int i = 1; i < n; i++){
            for(int j = 1; j < m-1; j++){
                if(grid[i][j] == 1){
                    int h1 = grid1[i-1][j-1];
                    int h2 = grid1[i-1][j+1];

                    if(grid[i-1][j] == 1){
                        grid1[i][j] = 1 + Math.min(h1,h2);
                        ans += grid1[i][j] - 1;
                    }
                }
            }
        }
        for(int i = n-2; i >= 0; i--){
            for(int j = 1; j < m-1; j++){
                if(grid[i][j] == 1){
                    int h1 = grid2[i+1][j-1];
                    int h2 = grid2[i+1][j+1];

                    if(grid[i+1][j] == 1){
                        grid2[i][j] = 1 + Math.min(h1,h2);
                        ans += grid2[i][j] - 1;
                    }
                }
            }
        }

        return ans;
    }
}