class Solution {

    public String encode(List<String> strs) {
        if (strs.size() == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        
        for (String str : strs) {
            sb.append(String.valueOf(str.length()) + "#" + str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();

        if (str.isEmpty()) {
            return res;
        }

        int i = 0;

        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                ++j;
            }

            int len = Integer.valueOf(str.substring(i, j));
            res.add(str.substring(j + 1, j + 1 + len));

            i = j + 1 + len;
        }

        return res;
    }
}
