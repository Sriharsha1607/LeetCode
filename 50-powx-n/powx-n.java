class Solution {
    public double myPow(double x, int n) {
        long temp = n;
        if(temp < 0){
            return (1.0/power(x, -temp));    
        }
        return power(x, temp);
    }
    public double power(double x, long n){
        if(n == 0) return 1.0;
        double half = power(x, n/2);
        if(n % 2 == 0){
            return (double) half*half;
        }    
        return (double) half*half*x;
    }
}