class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // maintain original order
        HashMap<Integer, Integer> res = new HashMap<>();
        int[] initQueries = queries.clone();

        Arrays.sort(intervals, (i1, i2) -> {
            if (i1[0] != i2[0]) {
                return i1[0] - i2[0];
            }
            return i1[1] - i2[1];
        });

        Arrays.sort(queries);

        // Check
        // for (int[] interval : intervals) {
        //     System.out.println(Arrays.toString(interval));
        // }
        // System.out.println(Arrays.toString(queries));
        
        // 2 part: (size, right)
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>((p1, p2) -> {
            if (p1.getKey() != p2.getKey()) {
                return p1.getKey() - p2.getKey();
            }

            return p1.getValue() - p2.getValue();
        });

        int intervalIdx = 0;

        for (int query : queries) {
            if (res.containsKey(query)) {
                continue;
            }

            // add valid intervals
            while (intervalIdx < intervals.length) {
                if (intervals[intervalIdx][0] <= query) {
                    pq.add(new Pair<>(intervals[intervalIdx][1] - intervals[intervalIdx][0] + 1, intervals[intervalIdx][1]));
                    intervalIdx++;
                }
                else {
                    break;
                }
            }

            // remove invalid intervals
            while (!pq.isEmpty() && pq.peek().getValue() < query) {
                pq.poll();
            }
            
            if (!pq.isEmpty()) {
                res.put(query, pq.peek().getKey());
            }
            else {
                res.put(query, -1);
            }
        }

        int[] finalRes = new int[initQueries.length];
        for (int i = 0; i < initQueries.length; ++i) {
            finalRes[i] = res.get(initQueries[i]);
        }

        return finalRes;
    }
}