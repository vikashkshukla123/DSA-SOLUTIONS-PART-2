class DSU{
    public int parent[];
    public int rank[];

    public int findParent(int a){
        if(parent[a] == a){
            return a;
        }

        return parent[a] = findParent(parent[a]);
    }


    public void Union(int a, int b){
        int parentA = findParent(a);
        int parentB = findParent(b);

        if(rank[parentA] < rank[parentB]){
            parent[parentA] = parentB;
        }else if(rank[parentB]  < rank[parentA]){
            parent[parentB] = parentA;

        }else{
            parent[parentA] = parentB;
            rank[parentB]++;
        }
    }
}
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {   
        DSU dsu = new DSU();
        dsu.parent = new int[n];
        dsu.rank = new int[n];
        for(int i = 0; i < n; i++){
            dsu.parent[i] = i;
            dsu.rank[i] = -1;
        }

        boolean ans[] = new boolean[requests.length];
        for(int i = 0; i < requests.length; i++){
            int a = requests[i][0];
            int b = requests[i][1];

            int a_parent = dsu.findParent(a);
            int b_parent = dsu.findParent(b);

            boolean canFriends = true;
            for(int j = 0; j < restrictions.length; j++){
                 int a_ = dsu.findParent(restrictions[j][0]);
                 int b_ = dsu.findParent(restrictions[j][1]);

                 if((a_ == a_parent && b_ == b_parent) || (a_ == b_parent && b_ == a_parent)){
                    canFriends = false;
                    break;
                    
                 }
            }

            if(canFriends){
                dsu.Union(a,b);
                ans[i] = true;
            }else{
                ans[i] = false;
            }

            
        }



return ans;

        
    }
}