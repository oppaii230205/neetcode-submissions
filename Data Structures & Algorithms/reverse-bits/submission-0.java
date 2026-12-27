class Solution {

    public int reverseBits(int n) {
        int[] bits = new int[32];

        for (int i = 0; i < 32; ++i) {
            bits[i] = (n >> i) & 1;
        }

        // Convert back to value, but from right -> left
        int res = 0;
        for (int i = 0; i < 32; ++i) {
            // if (bits[i] == 1) {
            //     res |= (1 << (31 - i));
            // }
            res |= (bits[i] << (31 - i));
        }

        return res;
    }
}