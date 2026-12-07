class DSU{
    public int []parent;
    public int []rank;
    
    public int findParent(int a){
        if(parent[a] == a){
            return a;
        }
        return parent[a] = findParent(parent[a]);
    }

    public void Union(int a, int b){
        int parent_a = findParent(a);
        int parent_b = findParent(b);

        if(rank[parent_a] < rank[parent_b]){
            parent[parent_a] = parent_b;
        }else if(rank[parent_b] < rank[parent_a]){
            parent[parent_b] = parent_a;
        }else{
            parent[parent_b] = parent_a;
            rank[parent_a]++;
        }
    }

}
class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        DSU dsu = new DSU();
        Set<Integer>st = new HashSet<>();
        Map<Integer,Integer>mp = new HashMap<>();
        for(int i = 0; i < n; i++){
            st.add(nums[i]);
            mp.put(nums[i],i);
        }
        dsu.parent = new int[n + 1];
        dsu.rank = new int[n + 1];
         for(int i = 0; i < dsu.parent.length; i++){
            dsu.parent[i] = i;
            dsu.rank[i] = 0;
        }
        int i = 0;
        int j = n-1;
        while(i <= j){
            dsu.Union(mp.get(nums[i]),mp.get(nums[j]));
            i++;
            j--;
        }

        Set<Integer>st1 = new HashSet<>();
        for(int k = 0; k < n; k++){
            int parent = dsu.findParent(mp.get(nums[k]));
            st1.add(parent);
        }
  return st.size() - st1.size();
    }
}