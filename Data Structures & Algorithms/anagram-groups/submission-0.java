class Solution {
    public String toHashedString(String s) {
        int[] count = new int[26];

        for (int i = 0; i < s.length(); ++i) {
            count[s.charAt(i) - 'a']++;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; ++i) {
            if (count[i] > 0) {
                sb.append(String.valueOf(count[i]));
                sb.append((char)('a' + i));
            }
        }

        return sb.toString();
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();

        HashMap<String, List<String>> mp = new HashMap<>();
        for (String s : strs) {
            String hashedString = toHashedString(s);
            if (!mp.containsKey(hashedString)) {
                mp.put(hashedString, new ArrayList<>());
            }
            mp.get(hashedString).add(s);
        }

        for (List<String> list : mp.values()) {
            res.add(list);
        }

        return res;
    }
}