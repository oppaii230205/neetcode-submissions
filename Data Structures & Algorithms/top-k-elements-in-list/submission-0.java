// Time: O(k logn)
// Space: O(n)
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();

        for (int num : nums) {
            if (!count.containsKey(num)) {
                count.put(num, 1);
            }
            else {
                count.put(num, count.get(num) + 1);
            }
        }

        // (count, val)
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>((p1, p2) -> {
            return p2.getKey() - p1.getKey();
        });

        Set<Integer> visited = new HashSet<>();
        for (int num : nums) {
            if (!visited.contains(num)) {
                pq.add(new Pair<>(count.get(num), num));
                visited.add(num);
            }
        }

        int[] res = new int[k];
        for (int i = 0; i < k; ++i) {
            res[i] = pq.poll().getValue();
        }

        return res;
    } 
}