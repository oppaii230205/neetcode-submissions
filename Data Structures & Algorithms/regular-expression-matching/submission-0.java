class Solution {
    public boolean dfs(String s, String p, int i, int j, Map<Pair<Integer, Integer>, Boolean> dp) {
        if (i >= s.length() && j >= p.length()) {
            return true;
        }

        if (j >= p.length()) {
            return false;
        }   
        
        Pair<Integer, Integer> k = new Pair<>(i, j);
        if (dp.containsKey(k)) {
            return dp.get(k);
        }

        boolean match = i < s.length() && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            boolean res = dfs(s, p, i, j + 2, dp) || (match ? dfs(s, p, i + 1, j, dp) : false);
            dp.put(k, res);
            return res;
        }
        else if (match) {
            boolean res = dfs(s, p, i + 1, j + 1, dp);
            dp.put(k, res);
            return res;
        }

        dp.put(k, false);
        return false;
    }

    public boolean isMatch(String s, String p) {
        Map<Pair<Integer, Integer>, Boolean> dp = new HashMap<>();
        return dfs(s, p, 0, 0, dp);
    }
}