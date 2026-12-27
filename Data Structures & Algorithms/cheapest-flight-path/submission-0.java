class Solution {
    record Node(int node, int cost, int order) {}

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // Build adjacency list
        List<Pair<Integer, Integer>>[] adj = new ArrayList[n];

        for (int i = 0; i < n; ++i) {
            adj[i] = new ArrayList<>();
        }

        for (int[] flight : flights) {
            adj[flight[0]].add(new Pair<>(flight[1], flight[2]));
        }

        // BFS (or Dijkstra actually)
        PriorityQueue<Node> pq = new PriorityQueue<>((n1, n2) -> n1.cost - n2.cost);
        pq.add(new Node(src, 0, 1));

        boolean[] visited = new boolean[n];
        int[] orders = new int[n];
        for (int i = 0; i < n; ++i) {
            visited[i] = false;
            orders[i] = Integer.MAX_VALUE;
        }

        while (!pq.isEmpty()) {
            Node curNode = pq.poll();

            // Normal Dijkstra would only require first clause
            if (visited[curNode.node] && curNode.order > orders[curNode.node]) {
                continue;
            }

            // Only run the above code if:
            // 1. not visited yet
            // 2. visited and order < previous order

            visited[curNode.node] = true;
            orders[curNode.node] = curNode.order;
            // System.out.println(curNode.node);

            if (curNode.node == dst) {
                return curNode.cost;
            }

            if (curNode.order + 1 <= k + 2) {
                for (Pair<Integer, Integer> p : adj[curNode.node]) {
                    if (!visited[p.getKey()] || curNode.order + 1 < orders[p.getKey()]) {
                        pq.add(new Node(p.getKey(), curNode.cost + p.getValue(), curNode.order + 1));
                    }
                }
            }
        }

        return -1;
    }
}