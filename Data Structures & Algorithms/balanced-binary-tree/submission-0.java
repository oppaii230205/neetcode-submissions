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
    // {isBalanced, height}
    public Pair<Boolean, Integer> dfs(TreeNode cur) {
        if (cur == null) {
            return new Pair<>(true, 0);
        }

        Pair<Boolean, Integer> pLeft = dfs(cur.left);
        if (pLeft.getKey() == false) {
            return new Pair<>(false, -1);
        }

        Pair<Boolean, Integer> pRight = dfs(cur.right);
        if (pRight.getKey() == false) {
            return new Pair<>(false, -1);
        }

        if (Math.abs(pLeft.getValue() - pRight.getValue()) > 1) {
            return new Pair<>(false, -1);
        }

        return new Pair<>(true, Math.max(pLeft.getValue(), pRight.getValue()) + 1);
    }

    public boolean isBalanced(TreeNode root) {
        return dfs(root).getKey();
    }
}