/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */

class Solution {
public:
    void searchAndCount(TreeNode* curr, TreeNode* target, unordered_map<int, int>& mp, TreeNode*& res) {    
        mp[curr->val]++;

        if (mp[curr->val] == 2) {
            res = curr;
        }

        if (curr->val == target->val) {
            return;
        }

        else if (curr->val < target->val) {
            searchAndCount(curr->right, target, mp, res);
        }
        else {
            searchAndCount(curr->left, target, mp, res);
        }
    }

    TreeNode* lowestCommonAncestor(TreeNode* root, TreeNode* p, TreeNode* q) {
        unordered_map<int, int> mp;
        TreeNode* res;

        searchAndCount(root, p, mp, res);
        searchAndCount(root, q, mp, res);

        return res;
    }
};