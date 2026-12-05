class Solution {
public:
    string resultingString(string s) {
        int n = s.length();
        stack<char>st;
        int i = 0;
        while(i < n){
            if(!st.empty() && (abs(st.top() - s[i]) == 1 || abs(st.top() - s[i]) == 25)){
                st.pop();
            }else{
                st.push(s[i]);
            }
            i++;
        }
        string ans = "";
        while(!st.empty()){
            ans += st.top();
            st.pop();
        }
        reverse(ans.begin(),ans.end());

        return ans;
    }
};