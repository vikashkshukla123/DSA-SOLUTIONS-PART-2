class DSU{
    public : 
    vector<int>parent;
    vector<int>rank;

    

    int findParent(int a){
        if(parent[a] == a){
            return a;
        }
        return parent[a] = findParent(parent[a]);
    }

    void Union(int a, int b){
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
};
class Solution {
public:
    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        DSU *dsu = new DSU();
        int n = s.length();
        dsu->parent.resize(n);
        dsu->rank.resize(n);
        for(int i = 0; i < n; i++){
            dsu->parent[i] = i;
            dsu->rank[i] = 0;
        }

        int m = pairs.size();
        for(int i = 0; i < m; i++){
           vector<int>ls = pairs[i];
           int a = ls[0];
           int b = ls[1];

           dsu->Union(a,b);
            
        }
        unordered_map<int,vector<int>>mp;
        for(int i = 0; i < n; i++){
            int parent = dsu->findParent(i);
            mp[parent].push_back(i);
        }

        vector<char>res(n);
        for(auto it = mp.begin(); it != mp.end(); it++){
            int parent = it->first;
            vector<int>child = it->second;
            string str = "";
            for(int j = 0; j < child.size(); j++){
                str += s[child[j]];
            }
            sort(str.begin(),str.end());
            for(int j = 0; j < child.size(); j++){
                res[child[j]] = str[j];
            }
        }

        string ans = "";
        for(int i = 0; i < n; i++){
            ans += res[i];
        }
        return ans;
        
    }
};