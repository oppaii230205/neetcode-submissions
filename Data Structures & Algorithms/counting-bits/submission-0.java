// 1. O(nlogn): For each num, find number of '1' used
// 2. O(n)
class Solution {
    public void updateBits(int[] bits) {
        int idx = 31;
        while (idx >= 0 && bits[idx] == 1) {
            --idx;
        }

        bits[idx] = 1;
        for (int i = idx + 1; i < 32; ++i) {
            bits[i] = 0;
        }
    }

    public int countBits(int[] bits) {
        int res = 0;
        for (int i = 0; i < 32; ++i) {
            if (bits[i] == 1) {
                ++res;
            }
        }

        return res;
    }

    public int[] countBits(int n) {
        int[] bits = new int[32];
        int[] res = new int[n + 1];
        res[0] = 0;

        for (int i = 1; i <= n; ++i) {
            updateBits(bits);
            res[i] = countBits(bits);
        }

        return res;
    }
}