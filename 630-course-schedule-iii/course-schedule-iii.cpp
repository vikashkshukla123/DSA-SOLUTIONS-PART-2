class Solution {
public:
    int scheduleCourse(vector<vector<int>>& courses) {
        sort(courses.begin(),courses.end(),[&](vector<int>&a,vector<int>&b){
            return (a[1] < b[1]);
        });

        int start = 0;
        priority_queue<int>pq;
        for(int i = 0; i < courses.size(); i++){
            start = start + courses[i][0];
            pq.push(courses[i][0]);

            if(start > courses[i][1]){
                start -= pq.top();
                pq.pop();
            }
            
        

        }
return pq.size();


        
    }
};