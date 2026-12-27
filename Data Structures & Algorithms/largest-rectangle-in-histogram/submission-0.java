class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Pair<Integer, Integer>> stack = new ArrayDeque<>(); // (index, height)
        int res = 0;

        for (int i = 0; i < heights.length; ++i) {
            int start = i;

            while (!stack.isEmpty() && stack.peek().getValue() > heights[i]) {
                Pair<Integer, Integer> p = stack.pop();

                res = Math.max(res, p.getValue() * (i - p.getKey()));
                start = p.getKey();
            }

            stack.push(new Pair<>(start, heights[i]));
        }

        while (!stack.isEmpty()) {
            Pair<Integer, Integer> p = stack.pop();

            res = Math.max(res, p.getValue() * (heights.length - p.getKey()));
        }

        return res;
    }
}