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
    int cur = 0;

    public int inOrder(TreeNode root, int k) {
        if (root == null) {
            return -1;
        }

        int left = inOrder(root.left, k);
        
        if (left != -1) {
            return left;
        }

        ++cur;
        if (cur == k) {
            return root.val;
        }

        int right = inOrder(root.right, k);

        if (right != -1) {
            return right;
        }

        return -1;
    }

    public int kthSmallest(TreeNode root, int k) {
        return inOrder(root, k);
    }
}