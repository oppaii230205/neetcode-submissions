class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<Pair<Integer, Integer>>[] adjList = new ArrayList[n + 1];

        for (int i = 1; i <= n; ++i) {
            adjList[i] = new ArrayList<>();
        }

        for (int[] time : times) {
            adjList[time[0]].add(new Pair<>(time[1], time[2]));
        }

        boolean[] visited = new boolean[n + 1];
        for (int i = 0; i < visited.length; ++i) {
            visited[i] = false;
        }
        int count = 0;

        // (node, totalTime)
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>((p1, p2) -> {
            return p1.getValue() - p2.getValue();
        }); // min-heap

        pq.add(new Pair<>(k, 0));

        while (!pq.isEmpty()) {
            Pair<Integer, Integer> pair = pq.poll();
            int cur = pair.getKey();
            int totalTime = pair.getValue();

            // Think of this situation: why we need this, although we've check to not adding visited node below
            // Answer: Although we've checked to only add unvisited neighbour,
            // there's still cases that is queue will contain duplicate nodes.
            // Ex: 1 -> {2, 3}; 2 -> {3} => 3 will appears 2 times.
            if (visited[cur]) {
                continue;
            }

            visited[cur] = true;
            ++count;

            if (count == n) {
                return totalTime;
            }

            for (Pair<Integer, Integer> neighbour : adjList[cur]) {
                if (!visited[neighbour.getKey()]) {
                    pq.add(new Pair<>(neighbour.getKey(), totalTime + neighbour.getValue()));
                }
            }        
        }

        return -1;
    }
}