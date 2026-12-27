class Solution {
    // n is positive
    public double pow(double x, long n) {
        if (n == 0) {
            return 1;
        }

        if (n == 1) {
            return x;
        }

        double res = pow(x, n / 2);

        if (n % 2 == 0) {
            return res * res;
        }
        else {
            return res * res * x;
        }
    }

    public double myPow(double x, int n) {
        if (n < 0) {
            return (double)1 / pow(x, -(long)n); // Handle edge case where n = -2^31
        }

        return pow(x, n);
    }
}