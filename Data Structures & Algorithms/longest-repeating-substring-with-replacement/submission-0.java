class Solution {
    private int findMax(int[] a) {
        int max = 0;
        for (int num : a) {
            max = Math.max(max, num);
        }

        return max;
    }

    public int characterReplacement(String s, int k) {
        int[] count = new int[26];

        int left = 0;
        int res = 0;
        for (int right = 0; right < s.length(); ++right) {
            count[s.charAt(right) - 'A']++;

            while ((right - left + 1) - findMax(count) > k) {
                System.out.println("left to exclude: " + left);
                count[s.charAt(left) - 'A']--;
                left++;
            }

            res = Math.max(res, right - left + 1);
        }

        return res;
    }
}