class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] lastIdx = new int[26];

        for (int i = 0; i < 26; ++i) {
            lastIdx[i] = -1;
        }

        for (int i = s.length() - 1; i >= 0; --i) {
            if (lastIdx[s.charAt(i) - 'a'] == -1) {
                lastIdx[s.charAt(i) - 'a'] = i;
            }
        }

        int start = 0;
        List<Integer> res = new ArrayList<>();

        while (start < s.length()) {
            int i = start;
            int end = lastIdx[s.charAt(start) - 'a'];

            while (i <= end) {
                end = Math.max(end, lastIdx[s.charAt(i) - 'a']);
                ++i;
            }

            res.add(end - start + 1);
            start = end + 1;
        }

        return res;
    }
}