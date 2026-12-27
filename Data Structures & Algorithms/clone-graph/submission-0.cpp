/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> neighbors;
    Node() {
        val = 0;
        neighbors = vector<Node*>();
    }
    Node(int _val) {
        val = _val;
        neighbors = vector<Node*>();
    }
    Node(int _val, vector<Node*> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
};
*/

// BFS solution
class Solution {
public:
    Node* cloneGraph(Node* node) {
        if (node == nullptr) {
            return nullptr;
        }

        queue<Node*> q;
        q.push(node);
        vector<bool> visited(101, false); 
        vector<Node*> mp(101, nullptr);

        while (!q.empty()) {
            Node* cur = q.front();
            q.pop();

            if (visited[cur->val]) {
                continue;
            }

            visited[cur->val] = true;

            if (mp[cur->val] == nullptr) { // node that not exist yet
                mp[cur->val] = new Node(cur->val);
            }

            for (auto& neighbor: cur->neighbors) {
                if (mp[neighbor->val] == nullptr) {
                    mp[neighbor->val] = new Node(neighbor->val);
                }

                // Connect both direction
                if (!visited[neighbor->val]) {
                    mp[cur->val]->neighbors.push_back(mp[neighbor->val]);
                    mp[neighbor->val]->neighbors.push_back(mp[cur->val]);
                    // Continue BFS (push original)
                    q.push(neighbor);
                }
            }
        }

        return mp[1];
    }
};