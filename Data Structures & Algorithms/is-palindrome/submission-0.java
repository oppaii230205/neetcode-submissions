class Solution {
    public boolean checkPalin(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder(s.length());

        for (char c : s.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                sb.append(c);
            }
            else if (c >= '0' && c <= '9') {
                sb.append(c);
            }
            else if (c >= 'A' && c <= 'Z') {
                sb.append((char)(c + 32));
            }
        }

        // System.out.println(sb); // OK

        return checkPalin(sb.toString());
    }
}