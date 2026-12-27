class Solution {
    // n is positive
    public double pow(double x, long n, HashMap<Long, Double> mp) {
        if (n == 0) {
            return 1;
        }

        if (n == 1) {
            return x;
        }

        if (mp.containsKey(n)) {
            return mp.get(n);
        }

        mp.put(n, pow(x, n / 2, mp) * pow(x, n - (n / 2), mp));
        return mp.get(n);
    }

    public double myPow(double x, int n) {
        HashMap<Long, Double> mp = new HashMap<>();
       
        if (n < 0) {
            return (double)1 / pow(x, -(long)n, mp); // Handle edge case where n = -2^31
        }

        return pow(x, n, mp);
    }
}