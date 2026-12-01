class Solution {
   long hcf(int a, int b){
        if(b == 0){
            return a;
        }
        return hcf(b, a % b);
    }
    long findlcm(int a, int b){
        return ((long)a * b / hcf(a,b));
    }
    boolean isPossible(long mid, int n, int a, int b, int c,long[]precompute){
        long n1 = mid / a;
        long n2 = mid / b;
        long n3 = mid / c;

        long n4 = mid / precompute[0];
        long n5 = mid / precompute[1];
        long n6 = mid / precompute[2];

        long n7 = mid / precompute[3];

        if((int)n1 + n2 + n3 - n4 - n5 - n6 + n7 >= n){
            return true;
        }
return false;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
         long mini = Math.min(a,Math.min(b,c));
         long low = mini;
         long high = n * mini;
         

         long ans = 0;
         long []precompute = new long[4];
         precompute[0] = findlcm(a,b);
         precompute[1] = findlcm(b,c);
         precompute[2] = findlcm(c,a);

         precompute[3] = (long)findlcm((int)precompute[0],c);
         while(low <= high){
            long mid = low + (high - low)/2;
            if(isPossible(mid,n,a,b,c,precompute)){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
         }
        return (int)ans;
    
    }
}