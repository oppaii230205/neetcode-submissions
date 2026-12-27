class Solution {
    public int dfs(String s, String t, int i, int j, Map<Pair<Integer, Integer>, Integer> dp) {
        if (j == t.length()) {
            return 1;
        }

        if (i == s.length()) {
            return 0;
        }

        Pair<Integer, Integer> p = new Pair<>(i, j);
        if (dp.containsKey(p)) {
            return dp.get(p);
        }

        int res = dfs(s, t, i + 1, j, dp) + (s.charAt(i) == t.charAt(j) ? dfs(s, t, i + 1, j + 1, dp) : 0);
        dp.put(p, res);
        return res;
    }

    public int numDistinct(String s, String t) {
        Map<Pair<Integer, Integer>, Integer> dp = new HashMap<>();
        return dfs(s, t, 0, 0, dp);
    }
}