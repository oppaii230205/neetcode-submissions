class Solution {
    public int[] plusOne(int[] digits) {
        int i = digits.length - 1;
        digits[i]++;

        while (i > 0 && digits[i] >= 10) {
            digits[i - 1] += digits[i] / 10;
            digits[i] %= 10;
            --i;
        }

        if (digits[0] >= 10) {
            int[] temp = new int[digits.length + 1];
            temp[0] = digits[0] / 10;
            digits[0] %= 10;

            for (int j = 1; j <= digits.length; ++j) {
                temp[j] = digits[j - 1];
            }

            digits = temp;
        }

        return digits;
    }
}