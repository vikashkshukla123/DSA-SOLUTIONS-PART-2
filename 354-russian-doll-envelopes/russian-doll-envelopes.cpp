class Solution {
public:
int max(int a, int b){
    if(a < b) return b;
    return a; 
}
int solve(int idx,vector<vector<int>>&envelopes){
    int n = envelopes.size();
    vector<int>res;
    int ans = 0;
    for(int i = 0; i < n; i++){
        int val = envelopes[i][1];
        int idx = lower_bound(res.begin(),res.end(),val) - res.begin();
        if(idx >= res.size()){
            res.push_back(val);

        }else{
            res[idx] = val;
        }
        ans = max(ans,res.size());
    }
    return ans;
}
    int maxEnvelopes(vector<vector<int>>& envelopes) {
        sort(envelopes.begin(),envelopes.end(),[&](vector<int>&a, vector<int>&b){
           if(a[0] != b[0]){
            return a[0] < b[0];
           }
           return a[1] > b[1];
        });


        return solve(0,envelopes);
        
    }
};