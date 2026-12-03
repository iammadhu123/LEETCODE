class Solution {
    public double myPow(double x, int n) {
        return Pow(x, (long) n);
    }
    public double Pow(double x, long n) {
        if(n == 0) {
            return 1;
        }

        if(n < 0) {
            return 1/Pow(x, -n);
        }

        double half = Pow(x, n/2);
        double ans = half * half;

        if(n % 2 == 0) {
            return ans;
        } else {
            return x * ans;
        }






        // long N = n;

        // if (N < 0) {
        //     x = 1 / x;
        //     N = -N;
        // }

        // double half = myPow(x, (int)N/2);
        // double ans = half * half ;
 
        // if (N % 2 == 0) {
        //     return ans;
        // } 

        // return x * ans;
    }
}