class Solution {
    private boolean isSatisfied(Map<Character, Integer> sCount, Map<Character, Integer> tCount) {
        for (Character c : tCount.keySet()) {
            if (!sCount.containsKey(c) || sCount.get(c) < tCount.get(c)) {
                return false;
            }
        }

        return true;
    }

    public String minWindow(String s, String t) {
        Map<Character, Integer> sCount = new HashMap<>();
        Map<Character, Integer> tCount = new HashMap<>();

        for (char c : t.toCharArray()) {
            tCount.put(c, tCount.getOrDefault(c, 0) + 1);
        }

        int have = 0;
        int need = tCount.size();

        int leftAns = -1;
        int rightAns = -1;
        int minLen = Integer.MAX_VALUE;

        int l = 0;
        for (int r = 0; r < s.length(); ++r) {
            sCount.put(s.charAt(r), sCount.getOrDefault(s.charAt(r), 0) + 1);
            
            if (tCount.containsKey(s.charAt(r)) && sCount.get(s.charAt(r)).intValue() == tCount.get(s.charAt(r)).intValue()) {
                have++;
            }

            // while (isSatisfied(sCount, tCount)) {
            while (have == need) {
                if (minLen > r - l + 1) {
                    minLen = r - l + 1;
                    leftAns = l;
                    rightAns = r;
                }

                sCount.put(s.charAt(l), sCount.get(s.charAt(l)) - 1);
                if (tCount.containsKey(s.charAt(l)) && sCount.get(s.charAt(l)) < tCount.get(s.charAt(l))) {
                    have--;
                }
                l++;
            }
        }

        return minLen != Integer.MAX_VALUE ? s.substring(leftAns, rightAns + 1) : "";
    }
}