class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        int n = words.size();
        vector<string>prefixStrings(n);
        prefixStrings[0] = words[0];
        for(int i = 1; i < n; i++){
            prefixStrings[i] = prefixStrings[i-1] + words[i];
        }

        for(int i = 0; i < n; i++){
            if(prefixStrings[i] == s){
                return true;
            }
        }
        return false;
        
    }
};