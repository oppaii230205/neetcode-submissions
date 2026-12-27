class Solution {
    public boolean backtrack(String s, int open, int i, Map<Pair<Integer, Integer>, Boolean> cache) {
        if (i == s.length()) {
            if (open == 0) {
                return true;
            }
            else {
                return false;
            }
        }

        Pair<Integer, Integer> p = new Pair<>(open, i);
        if (cache.containsKey(p)) {
            return cache.get(p);
        }

        if (open < 0) {
            // cache.put(p, false);
            return false;
        }

        if (s.charAt(i) == '(') {
            cache.put(p, backtrack(s, open + 1, i + 1, cache));
            return cache.get(p);
        }
        else if (s.charAt(i) == ')') {
            cache.put(p, backtrack(s, open - 1, i + 1, cache));
            return cache.get(p);
        }
        else { // character `*`
            // Case 1: nothing
            if (backtrack(s, open, i + 1, cache)) {
                cache.put(p, true);
                return true;
            }

            // Case 2: '('
            if (backtrack(s, open + 1, i + 1, cache)) {
                cache.put(p, true);
                return true;
            }

            // Case 3: ')'
            if (backtrack(s, open - 1, i + 1, cache)) {
                cache.put(p, true);
                return true;
            }

            cache.put(p, false);
            return false;
        }
    }

    public boolean checkValidString(String s) {
        Map<Pair<Integer, Integer>, Boolean> cache = new HashMap<>(); // (open, i) -> valid or not
        return backtrack(s, 0, 0, cache);
    }
}