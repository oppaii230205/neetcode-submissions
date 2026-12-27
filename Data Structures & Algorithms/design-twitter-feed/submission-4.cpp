#include <algorithm>
class Twitter {
private:
    int timestamp;
    static unordered_map<int, int> timestampOfTweet;

    struct Compare {
        bool operator()(const tuple<int, int, int>& a, const tuple<int, int, int>& b) {
            return Twitter::timestampOfTweet[get<0>(a)] < Twitter::timestampOfTweet[get<0>(b)];    
        }
    };

    unordered_map<int, vector<int>> ownPosts;
    unordered_map<int, unordered_set<int>> followings;

public:

    Twitter(): timestamp(0) {
        
    }
    
    void postTweet(int userId, int tweetId) {
        ++timestamp;
        timestampOfTweet[tweetId] = timestamp;
        ownPosts[userId].push_back(tweetId);
    }
    
    vector<int> getNewsFeed(int userId) {
        followings[userId].insert(userId); // assume this

        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, Compare> pq;

        for (auto& followee : followings[userId]) {
            if (!ownPosts.contains(followee))
                continue;

            int len = ownPosts[followee].size();
            pq.emplace(ownPosts[followee][len - 1], followee, len - 1); // [tweetId, followee, index]
        }

        vector<int> res;

        while (!pq.empty() && res.size() < 10) {
            auto [tweetId, followee, index] = pq.top();
            pq.pop();
            res.push_back(tweetId);

            // Add previous element to continue comparing
            if (index > 0) {
                pq.emplace(ownPosts[followee][index - 1], followee, index - 1);
            }
        }

        return res;
    }
    
    void follow(int followerId, int followeeId) {
        if (followerId == followeeId)
            return;

        followings[followerId].insert(followeeId);
    }
    
    void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId)
            return;

        followings[followerId].erase(followeeId);
    }
};

// static member definition
unordered_map<int, int> Twitter::timestampOfTweet;
