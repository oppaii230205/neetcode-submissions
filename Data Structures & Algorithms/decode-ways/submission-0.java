class Solution {
    private int dfs(String s, int i, Map<Integer, Integer> dp) {
        if (i == s.length()) {
            return 1;
        }

        if (s.charAt(i) == '0') {
            return 0;
        }

        if (dp.containsKey(i)) {
            return dp.get(i);
        }

        int firstChoice = dfs(s, i + 1, dp); // pick 1 character to encode
        int secondChoice = 0 ; // pick 2 characters to encode
        
        if (i < s.length() - 1 && s.substring(i, i + 2).compareTo("10") >= 0 && s.substring(i, i + 2).compareTo("26") <= 0) {
            secondChoice = dfs(s, i + 2, dp);
        }

        dp.put(i, firstChoice + secondChoice);
        return firstChoice + secondChoice;
    }

    public int numDecodings(String s) {
        Map<Integer, Integer> dp = new HashMap<>();
        return dfs(s, 0, dp);
    }
}