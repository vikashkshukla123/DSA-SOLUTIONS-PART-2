class DSU{
    public int[]parent;
    public int[]rank;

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
        }else if(rank[parentB] < rank[parentA]){
            parent[parentB] = parentA;
        }else{
            parent[parentB] = parentA;
            rank[parentA]++; 
        }
    }


}
class Solution {
    public int largestComponentSize(int[] nums) {
        int n = nums.length;
        int maxi = -1;
        for(int i = 0; i < n; i++){
            maxi = Math.max(maxi,nums[i]);
        }

        DSU dsu = new DSU();
        dsu.parent = new int[maxi + 1];
        dsu.rank = new int[maxi + 1];
        for(int i = 0; i <= maxi; i++){
            dsu.parent[i] = i;
            dsu.rank[i] = 0;
        }

        for(int ele : nums){
            for(int i = 2; i * i <= ele; i++){
                if(ele % i == 0){
                    dsu.Union(i,ele);

                    if(ele / i != i ){
                        dsu.Union(ele / i,ele);
                    }
                }
            }
        }
        Map<Integer,Integer>mp = new HashMap<>();
        int ans = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            int parent = dsu.findParent(nums[i]);
            mp.put(parent,mp.getOrDefault(parent,0) + 1);
            ans = Math.max(ans,mp.get(parent));
        }


return ans;


    }
}