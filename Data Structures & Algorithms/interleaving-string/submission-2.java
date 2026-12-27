// Backtracking in different way + cache (memoization)
class Solution {
    boolean backtrack(String s1, int i1, String s2, int i2, String s3, HashMap<Pair<Integer, Integer>, Boolean> mp) {
        if (i1 == s1.length() && i2 == s2.length()) {
            return true;
        }

        if (mp.containsKey(new Pair<>(i1, i2))) {
            return mp.get(new Pair<>(i1, i2));
        }

        if (i1 < s1.length() && s1.charAt(i1) == s3.charAt(i1 + i2) && backtrack(s1, i1 + 1, s2, i2, s3, mp)) {
            // mp.put(new Pair<>(i1, i2), true); // can skip this because we found 1 valid answer -> return immediately
            return true;
        }

        if (i2 < s2.length() && s2.charAt(i2) == s3.charAt(i1 + i2) && backtrack(s1, i1, s2, i2 + 1, s3, mp)) {
            // mp.put(new Pair<>(i1, i2), true); // similar to above
            return true;
        }

        mp.put(new Pair<>(i1, i2), false);
        return false;
    }

    public boolean isInterleave(String s1, String s2, String s3) {
        if (s3.length() != s1.length() + s2.length()) {
            return false;
        }

        HashMap<Pair<Integer, Integer>, Boolean> mp = new HashMap<>();

        return backtrack(s1, 0, s2, 0, s3, mp);
    }
}