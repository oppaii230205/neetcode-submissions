class Solution {
    private boolean isOpen(char c) {
        return (c == '(' || c == '[' || c == '{');
    }

    private boolean isSameType(char open, char close) {
        if (open == '(') {
            return close == ')';
        }

        if (open == '[') {
            return close == ']';
        }

        if (open == '{') {
            return close == '}';
        }

        return false; // never reach
    }

    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (isOpen(c)) {
                st.push(c);
            }
            else {
                if (st.isEmpty()) {
                    return false;
                }

                if (!isSameType(st.peek(), c)) {
                    return false;
                }

                st.poll();
            }
        }

        if (!st.isEmpty()) {
            return false;
        }

        return true;
    }
}