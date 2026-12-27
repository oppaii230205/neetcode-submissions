class Solution {
    public void backtrack(List<String> res, StringBuilder sb, int cur, int nLeft, int nRight, int n) {
        if (cur == 2 * n) {
            res.add(sb.toString());
        }

        if (nLeft < n) {
            sb.setCharAt(cur, '(');
            backtrack(res, sb, cur + 1, nLeft + 1, nRight, n);
            // sb.setCharAt(cur, '#'); // just canonical thing for backtrack kkk
        }

        if (nRight < n && nRight < nLeft) {
            sb.setCharAt(cur, ')');
            backtrack(res, sb, cur + 1, nLeft, nRight + 1, n);
            // sb.setCharAt(cur, '#'); // just canonical thing for backtrack kkk
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder(2 * n);
        
        // just to ensure size of sb is 2 * n
        for (int i = 0; i < 2 * n; ++i) {
            sb.append("#"); 
        }

        backtrack(res, sb, 0, 0, 0, n);

        return res;
    }
}