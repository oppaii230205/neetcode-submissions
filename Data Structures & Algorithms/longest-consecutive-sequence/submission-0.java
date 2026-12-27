class Solution {
    class UnionFind {
        HashMap<Integer, Integer> parent;
        HashMap<Integer, Integer> size;

        public UnionFind() {
            parent = new HashMap<>();
            size = new HashMap<>();
        }

        public void init(int p) {
            parent.putIfAbsent(p, p);
            size.putIfAbsent(p, 1);
        }

        public int find(int p) {
            int root = p;

            while (root != parent.get(root)) {
                root = parent.get(root);
            }

            // Path compression
            while (p != root) {
                int next = parent.get(p);
                parent.put(p, root);
                p = next;
            }

            return root;
        }

        public void unite(int p, int q) {
            p = find(p);
            q = find(q);

            if (p == q) {
                return;
            }

            if (size.get(p) < size.get(q)) {
                parent.put(p, q);
                size.put(q, size.get(q) + size.get(p));
            }
            else {
                parent.put(q, p);
                size.put(p, size.get(p) + size.get(q));
            }
        }
    }

    public int longestConsecutive(int[] nums) {
        UnionFind uf = new UnionFind();

        for (int num : nums) {
            uf.init(num);
            if (uf.parent.containsKey(num - 1)) {
                uf.unite(num, num - 1);
            }
            if (uf.parent.containsKey(num + 1)) {
                uf.unite(num, num + 1);
            }
        }

        int res = 0;
        for (int num : nums) {
            res = Math.max(res, uf.size.get(num));
        }

        return res;
    }
}