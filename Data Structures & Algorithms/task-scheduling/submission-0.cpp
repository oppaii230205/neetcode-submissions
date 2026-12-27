class Solution {
public:
    int leastInterval(vector<char>& tasks, int n) {
        vector<int> count(26, 0);
        for (int i = 0; i < tasks.size(); ++i) {
            count[tasks[i] - 'A']++;
        }

        priority_queue<int> pq;
        queue<pair<int, int>> q; // (remaining intervals, time that able start again)

        for (int i = 0; i < 26; ++i) {
            if (count[i] != 0) {
                pq.push(count[i]);
                // cout << count[i] << endl;
            }
        }


        int curTime = 0;
        while (!pq.empty() || !q.empty()) {
            // Check queue to add task
            if (!q.empty() && q.front().second <= curTime) {
                pq.push(q.front().first);
                q.pop();
            }

            // Do task
            curTime++;
            if (pq.empty()) { // idle
                continue;
            }

            int remainTask = pq.top();
            // cout << remainTask <<  "-" << curTime << endl;
            pq.pop();
            if (remainTask > 1)
                q.push({remainTask - 1, curTime + n});
        }

        return curTime;
    }
};