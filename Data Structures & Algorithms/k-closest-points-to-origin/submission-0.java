class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((p1, p2) -> {
            int dis1 = p1[0] * p1[0] + p1[1] * p1[1];
            int dis2 = p2[0] * p2[0] + p2[1] * p2[1];

            return dis1 - dis2;
        });

        for (int[] p : points) {
            pq.add(p);
        }

        int[][] res = new int[k][2];
        for (int i = 0; i < k; ++i) {
            res[i] = pq.poll();
        }

        return res;
    }
}