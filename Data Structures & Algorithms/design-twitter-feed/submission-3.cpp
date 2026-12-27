#include <algorithm>
class Twitter {
private:
    int timestamp;
    vector<int> timestampOfTweet;
    vector<vector<int>> ownPosts;
    vector<set<int>> followings;

public:

    Twitter(): timestamp(0), timestampOfTweet(1001), ownPosts(101), followings(101) {
        
    }
    
    void postTweet(int userId, int tweetId) {
        ++timestamp;
        timestampOfTweet[tweetId] = timestamp;
        ownPosts[userId].push_back(tweetId);
    }
    
    vector<int> getNewsFeed(int userId) {
        vector<int> res(ownPosts[userId]);

        for (int followed : followings[userId]) {
            res.insert(res.end(), ownPosts[followed].begin(), ownPosts[followed].end());
        }

        sort(res.begin(), res.end(), [this](const int& a, const int& b) {return timestampOfTweet[a] > timestampOfTweet[b];});
        
        if (res.size() < 10)
            return res;

        vector<int> finalRes(10);
        
        int n = min(10, (int)res.size());
        for (int i = 0; i < n; ++i) {
            finalRes[i] = res[i];
        }

        return finalRes;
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
