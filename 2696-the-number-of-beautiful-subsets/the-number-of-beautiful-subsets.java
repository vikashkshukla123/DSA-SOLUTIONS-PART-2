class Solution {
    int cnt = 0;
    List<List<Integer>>global;
    List<Integer>ls;
    void solve(int idx, int[]nums){
        int n = nums.length;
        if(idx == n){
            global.add(new ArrayList<>(ls));
            return;
        }

        solve(idx + 1, nums);
        ls.add(nums[idx]);
        solve(idx + 1, nums);
        ls.remove(ls.size() - 1);

    }
    boolean checked(List<Integer>list, int k){
        if(list.size() == 1) return true;
        int n = list.size();
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(Math.abs(list.get(i) - list.get(j)) == k){
                    return false;
                }

            }
        }
        return true;
    }
    public int beautifulSubsets(int[] nums, int k) {
        int n = nums.length;
        global = new ArrayList<>();
        ls = new ArrayList<>();
        solve(0,nums);
        int ans = 0;
        for(List<Integer>list : global){
            boolean check = checked(list,k);
            if(!list.isEmpty() && check){
                ans++;
            }
        }


        

return ans;
        
    }
}