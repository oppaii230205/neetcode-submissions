class Solution {
    public boolean checkPalindrome(String s, int left, int right) {

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public void dfs(String s, int idx, LinkedList<String> cur, List<List<String>> res) {
        if (idx == s.length()) {
            res.add(cur.stream().toList());
        }

        for (int i = 1; i <= s.length() - idx; ++i) {
            if (checkPalindrome(s, idx, idx + i - 1)) {
                cur.add(s.substring(idx, idx + i));
                dfs(s, idx + i, cur, res);
                cur.removeLast();
            }
        }
    }

    public List<List<String>> partition(String s) {
        LinkedList<String> cur = new LinkedList<>();
        List<List<String>> res = new ArrayList<>();

        dfs(s, 0, cur, res);

        return res;
    }
}