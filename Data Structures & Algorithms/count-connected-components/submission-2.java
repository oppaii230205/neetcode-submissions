class Solution {
    class UnionFind {
        public int[] parents;
        public int[] sizes;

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
                parents[p] = parents[q];
                sizes[q] += sizes[p];
            }
            else {
                parents[q] = parents[p];
                sizes[p] += sizes[q];
            }
        }

        public int find(int p) {
            int root = p;

            while (root != parents[root]) {
                root = parents[root];
            }

            // Path compression
            while (p != root) {
                int next = parents[p];
                parents[p] = root;
                p = next;
            }

            return root;
        }

        public int countConnectedComponent() {
            int res = 0;

            for (int i = 0; i < parents.length; ++i) {
                // System.out.println("i: " + i + ", parent: " + parents[i]);
                if (i == parents[i]) {
                    ++res;
                }
            }

            return res;
        }
    }

    public int countComponents(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);

        for (int[] edge : edges) {
            uf.unite(edge[0], edge[1]);
        }

        return uf.countConnectedComponent();
    }
}
