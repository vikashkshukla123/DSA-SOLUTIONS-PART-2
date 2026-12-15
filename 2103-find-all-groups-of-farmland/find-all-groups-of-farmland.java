class Solution {
    int[][]dir = {{-1,0},{1,0},{0,-1},{0,1}};
    void solve(int r, int c,  int[]maxi, int[][]land, boolean[][]visited){
        int n = land.length;
        int m = land[0].length;
        visited[r][c] = true;
        for(int i = 0; i < 4; i++){
            int newr = r + dir[i][0];
            int newc = c + dir[i][1];

            if(newr >= 0 && newr < n && newc >= 0 && newc < m && visited[newr][newc] == false && land[newr][newc] == 1){
                maxi[0] = Math.max(maxi[0],newr);
                maxi[1] = Math.max(maxi[1],newc);

                solve(newr,newc,maxi,land,visited);
            }
        }


        
    }
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        boolean [][]visited = new boolean[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                visited[i][j] = false;
            }
        }

        List<int[]>res = new ArrayList<>();
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(land[i][j] == 1 && visited[i][j] == false){
                   int ans[] = new int[4];
                   int maxi[] = {i,j};
                   solve(i,j,maxi,land,visited);
                   res.add(new int[]{i,j,maxi[0],maxi[1]});
                   
                    
                }
            }
        }

        int resSize = res.size();
        int [][] actualAns = new int[resSize][4];
        for(int i = 0; i < resSize; i++){
            actualAns[i] = res.get(i);
        }
        return actualAns;
    }
}