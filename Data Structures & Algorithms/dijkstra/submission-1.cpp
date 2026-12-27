class Solution {
public:
    unordered_map<int, int> shortestPath(int n, vector<vector<int>>& edges, int src) {
        // Convert to Adjacency List
        vector<vector<pair<int, int>>> adj(n);

        for (auto e : edges) {
            adj[e[0]].push_back({e[1], e[2]});
        }

        unordered_map<int, int> shortest;

        // Create a min heap
        priority_queue<vector<int>, vector<vector<int>>, greater<vector<int>>> pq;
        pq.push({0, src});

        while (!pq.empty()) {
            auto temp = pq.top();
            pq.pop();
            int dist = temp[0];
            int node = temp[1];

            if (shortest.count(node) == 1) // Already found the shortest path for this node
                continue;

            shortest[node] = dist;

            // Update all path to the neighbour
            for (auto e : adj[node]) {
                int neighbour = e.first;
                int weight = e.second;

                // if (shortest.count(neighbour) == 1)
                //     continue;
                
                pq.push({dist + weight, neighbour});
            }        

        }

        for (int i = 0; i < n; i++) {
            if (shortest.count(i) == 0)
                shortest[i] = -1;
        }

        return shortest;
    }
};
