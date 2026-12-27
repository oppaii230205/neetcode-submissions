class Solution {
    public void dfs(String digits, int cur, StringBuilder sb, List<String> res, char[] alphabet) {
        if (cur == digits.length()) {
            res.add(sb.toString());
            return;
        }
        
        int digit = Integer.parseInt("" + digits.charAt(cur));
        int idx = 0;
        int len = 3;
        if (digit >= 8) {
            idx += 1;
        }
        if (digit == 7 || digit == 9) {
            len = 4;
        }

        idx += (digit - 2) * 3;

        for (int i = idx; i < idx + len; ++i) {
            sb.append(alphabet[i]);
            dfs(digits, cur + 1, sb, res, alphabet);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) {
            return new ArrayList<>();
        }

        char[] alphabet = new char[26];
        for (int i = 0; i < 26; ++i) {
            alphabet[i] = (char)('a' + i);
        }

        StringBuilder sb = new StringBuilder();
        List<String> res = new ArrayList<>();

        dfs(digits, 0, sb, res, alphabet);
        return res;
    }
}