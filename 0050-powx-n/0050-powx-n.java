class Solution {
    public double myPow(double x, int n) {
        
        long binForm = n;
        double ans = 1.0;
        double base = x;

        if(binForm < 0) {
            base = 1.0/base;
            binForm = -binForm;
        }
        while(binForm > 0) {
            if(binForm % 2 == 1) {
                ans *= base;
            }
            base *= base;
            binForm /= 2;
        }
        return Math.pow(x, n);
    }
}