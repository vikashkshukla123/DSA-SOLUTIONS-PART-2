class Solution {
public:
    int scheduleCourse(vector<vector<int>>& courses) {
        sort(courses.begin(),courses.end(),[&](vector<int>&a,vector<int>&b){
            return (a[1] < b[1]);
        });

        int start = 0;
        int totalCourses = 0;
        priority_queue<int>pq;
        for(int i = 0; i < courses.size(); i++){
            if(start + courses[i][0] <= courses[i][1]){
                totalCourses++;
                start = start + courses[i][0];
                pq.push(courses[i][0]);
            }else{
                if(!pq.empty()  && pq.top() > courses[i][0]){
                    int val = pq.top();
                    start -= val;
                    pq.pop();
                    start += courses[i][0];
                    pq.push(courses[i][0]);
    
                }
            }
        

        }
return totalCourses;


        
    }
};