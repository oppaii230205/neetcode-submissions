/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean dfs(TreeNode root, long alpha, long beta) {
        if (root == null) {
            return true;
        }

        if (root.val <= alpha || root.val >= beta) {
            return false;
        }

        if (!dfs(root.left, alpha, root.val)) {
            return false;
        }

        if (!dfs(root.right, root.val, beta)) {
            return false;
        }

        return true;
    }

    public boolean isValidBST(TreeNode root) {
        return dfs(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
}