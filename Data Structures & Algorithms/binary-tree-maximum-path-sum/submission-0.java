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
    private int max;

    public int dfs(TreeNode cur) {
        if (cur == null) {
            return 0;
        }

        int leftSum = dfs(cur.left);
        int rightSum = dfs(cur.right);

        max = Math.max(max, cur.val);
        max = Math.max(max, leftSum + cur.val);
        max = Math.max(max, rightSum + cur.val);
        max = Math.max(max, leftSum + rightSum + cur.val);

        return Math.max(Math.max(cur.val, leftSum + cur.val), rightSum + cur.val); // only keep 1 max sum branch
    }

    public int maxPathSum(TreeNode root) {
        max = root.val;

        dfs(root);
        return max;
    }
}