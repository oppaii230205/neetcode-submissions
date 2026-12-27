class Solution {
public:
    class UnionFind {
    public:
        vector<int> parents;
        vector<int> sizes;

        UnionFind(int n) {
            parents.resize(n);
            sizes.resize(n);
            for (int i = 0; i < n; ++i) {
                parents[i] = i;
                sizes[i] = 1; 
            }
        }

        void unite(int p, int q) {
            int root1 = find(p);
            int root2 = find(q);

            if (root1 == root2) {
                return;
            }

            if (sizes[root1] < sizes[root2]) {
                sizes[root2] += sizes[root1];
                parents[root1] = root2;
            }
            else {
                sizes[root1] += sizes[root2];
                parents[root2] = root1;
            }
        }

        int find(int p) {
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
    };

    int minCostConnectPoints(vector<vector<int>>& points) {
        int n = points.size();

        vector<vector<int>> dists; // (dis, node i, node j)

        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                int dist = abs(points[i][0] - points[j][0]) + abs(points[i][1] - points[j][1]);
                dists.push_back({dist, i, j});
            }
        }

        std::sort(dists.begin(), dists.end());

        UnionFind uf(n);
        int times = 0;
        int res = 0;
        for (int i = 0; i < dists.size(); ++i) {
            if (times == n - 1) {
                break;
            }

            int dist = dists[i][0];
            int p = dists[i][1];
            int q = dists[i][2];

            if (uf.find(p) == uf.find(q)) {
                continue;
            }

            times++;
            res += dist;
            uf.unite(p, q);
        }

        return res;
    }
};