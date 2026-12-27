class Solution {
    class UnionFind {
        private int[] parents;
        private int[] sizes;

        UnionFind(int n) {
            parents = new int[n];
            sizes = new int[n];

            for (int i = 0; i < n; ++i) {
                parents[i] = i;
                sizes[i] = 1;
            }
        }

        public void unite(int p, int q) {
            p = find(p);
            q = find(q);

            if (p == q) {
                return;
            }

            if (sizes[p] < sizes[q]) {
                sizes[q] += sizes[p];
                parents[p] = q;
            }
            else {
                sizes[p] += sizes[q];
                parents[q] = p;
            }
        }

        public int find(int p) {
            int root = p;

            while (root != parents[root]) {
                root = parents[root];
            }

            while (p != root) {
                int next = parents[p];
                parents[p] = root;
                p = next;
            }

            return root;
        } 

    }

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        UnionFind uf = new UnionFind(n + 1);

        for (int i = 0; i < n; ++i) {
            int[] edge = edges[i];

            if (uf.find(edge[0]) == uf.find(edge[1])) {
                return edge;
            }

            uf.unite(edge[0], edge[1]);
        }

        return new int[0]; // never reached
    }
}