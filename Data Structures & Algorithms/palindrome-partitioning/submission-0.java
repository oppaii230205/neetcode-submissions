class Solution {
    public boolean checkPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public void dfs(String s, int idx, List<String> cur, List<List<String>> res) {
        if (idx == s.length()) {
            res.add(cur.stream().toList());
        }

        for (int i = 1; i <= s.length() - idx; ++i) {
            if (checkPalindrome(s.substring(idx, idx + i))) {
                cur.add(s.substring(idx, idx + i));
                dfs(s, idx + i, cur, res);
                cur.remove(cur.size() - 1);
            }
        }
    }

    public List<List<String>> partition(String s) {
        List<String> cur = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();

        dfs(s, 0, cur, res);

        return res;
    }
}