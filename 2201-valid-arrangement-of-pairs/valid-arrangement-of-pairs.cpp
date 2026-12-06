class Solution {
public:
    vector<vector<int>> validArrangement(vector<vector<int>>& pairs) {
        int n = pairs.size();
        unordered_map<int,vector<int>>adj;
        unordered_map<int,int>indegree;
        unordered_map<int,int>outdegree;

        for(int i = 0; i < n; i++){
            int u = pairs[i][0];
            int v = pairs[i][1];
            adj[u].push_back(v);
            indegree[v]++;
            outdegree[u]++;
        }
        int startNode = pairs[0][0];
        for(auto it = adj.begin(); it != adj.end(); it++){
            int val = it->first;
            if(outdegree[val] - indegree[val] == 1){
                startNode = val;
                break;
            }
        }

        vector<int>eulerPath;
        stack<int>st;
        st.push(startNode);

        while(!st.empty()){
            int curr = st.top();
            if(!adj[curr].empty()){
                int ngbr = adj[curr].back();
                adj[curr].pop_back();
                st.push(ngbr);
            }else{
                eulerPath.push_back(curr);
                st.pop();
            }


        }
       reverse(eulerPath.begin(),eulerPath.end());
       vector<vector<int>>ans;
       int i = 0;
       while(i < n){
        ans.push_back({eulerPath[i],eulerPath[i+1]});
        i++;
       }
        return ans;
        
    }
};