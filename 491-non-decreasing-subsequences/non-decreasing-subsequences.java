class Solution {
    Set<List<Integer>>st;
    void solve(int idx, int prev, int[]nums, List<Integer>res){
        int n = nums.length;
        if(idx >= n){
            if(res.size() >= 2){
            st.add(new ArrayList<>(res));
            }
            return;
        }

        solve(idx+1, prev, nums,res);

        if(prev == -101 || nums[idx] >= prev){
            res.add(nums[idx]);
            solve(idx + 1, nums[idx], nums, res);
            res.remove(res.size() - 1);
        }
        


    }
    public List<List<Integer>> findSubsequences(int[] nums) {
        int n = nums.length;
        st = new HashSet<>();
        List<List<Integer>>ans = new ArrayList<>();
        List<Integer>res = new ArrayList<>();
        solve(0,Integer.MIN_VALUE,nums,res);
        for(List<Integer>ls : st){
            ans.add(new ArrayList<>(ls));

        }


        
        return ans;
    }
}