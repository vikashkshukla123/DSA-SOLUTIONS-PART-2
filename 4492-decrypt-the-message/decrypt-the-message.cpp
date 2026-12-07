class Solution {
public:
    string decryptMessage(string s) {
        int n = s.length();
        stringstream ss(s);
        vector<string>values;
        string value;

        while(ss >> value){
            values.push_back(value);
        }
        int m = values.size();
        string ans = "";
        for(int i = 0; i < m; i++){
            string str = values[i];
            int code = 0;
            int findPos = str.find('#');
            string number = str.substr(findPos + 1);

            int num = stoi(number);
            string res = "";
            for(int j = 0; j < findPos; j++){
                char ch = str[j];
                int val = ch - 'a';
                val = (val - num % 26 + 26) % 26;
                char newch = val + 'a';
                res += newch;

            }
            ans += res;
            ans += " ";



            
        }
 if(!ans.empty()){
    ans.pop_back();
 }
return ans;

        
    }
};