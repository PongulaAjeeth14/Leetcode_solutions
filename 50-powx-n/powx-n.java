class Solution {
    public double myPow(double x, int n) {

        // Convert int to long to avoid integer overflow
        long N = n;

        // Handle negative exponent
        if (N < 0) {
            return 1.0 / power(x, -N);
        }

        return power(x, N);
    }

    public double power(double x, long n) {

        // Base case
        if (n == 0) {
            return 1.0;
        }

        // Divide the problem into half
        double half = power(x, n / 2);

        // Even exponent
        if (n % 2 == 0) {
            return half * half;
        }

        // Odd exponent
        return x * half * half;
    }
}