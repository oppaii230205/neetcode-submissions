class Solution {
    public class UnionFind {
        int[] parents;
        int[] sizes;

        public UnionFind(int n) {
            parents = new int[n];
            sizes = new int[n];

            for (int i = 0; i < n; ++i) {
                parents[i] = i;
                sizes[i] = 1;
            }
        }

        public int find(int p) {
            int cur = p;

            while (cur != parents[cur]) {
                cur = parents[cur];
            }

            while (p != cur) {
                int next = parents[p];
                parents[p] = cur;
                p = next;
            }

            return cur;
        }

        public void union(int p, int q) {
            p = find(p);
            q = find(q);

            if (p == q) {
                return;
            }

            if (sizes[p] <= sizes[q]) {
                parents[p] = q;
                sizes[q] += sizes[p];
            }
            else {
                parents[q] = p;
                sizes[p] += sizes[q];
            }
        }
    }

    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) {
            return false;
        }

        UnionFind uf = new UnionFind(n);
        for (int[] edge : edges) {
            if (uf.find(edge[0]) == uf.find(edge[1])) {
                return false;
            }
            uf.union(edge[0], edge[1]);
        }

        return true;
    }
}
