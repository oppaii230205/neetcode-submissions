class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        Map<Integer, Integer> count = new TreeMap<>();

        for (int num : hand) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        for (var entry : count.entrySet()) {
            int key = entry.getKey();
            int val = entry.getValue();

            if (val == 0) {
                continue;
            }

            for (int num = key; num < key + groupSize; ++num) {
                if (count.getOrDefault(num, 0) < val) {
                    return false;
                }
                count.put(num, count.get(num) - val);
            }
        }

        return true;
    }
}