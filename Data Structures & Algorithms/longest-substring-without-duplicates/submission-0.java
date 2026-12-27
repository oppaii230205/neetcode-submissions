class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.isEmpty()) {
            return 0;
        }

        Set<Character> mp = new HashSet<>();

        int left = 0;
        int res = 1;
        for (int right = 0; right < s.length(); ++right) {
            while (left < s.length() && mp.contains(s.charAt(right))) {
                mp.remove(s.charAt(left));
                ++left;
            }
            
            mp.add(s.charAt(right));
            res = Math.max(res, right - left + 1);
        }

        return res;
    }
}