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
    // cur is for `preorder`, left & right is for `inorder`
    public TreeNode dfs(int[] preorder, int[] inorder, Map<Integer, Integer> mp, int cur, int left, int right) {
        if (left == right) {
            return new TreeNode(preorder[cur]);
        }

        if (left > right) {
            return null;
        }

        TreeNode node = new TreeNode(preorder[cur]);
        node.left = dfs(preorder, inorder, mp, cur + 1, left, mp.get(preorder[cur]) - 1);

        int leftLength = mp.get(preorder[cur]) - left;
        node.right = dfs(preorder, inorder, mp, cur + leftLength + 1, mp.get(preorder[cur]) + 1, right);

        return node;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < inorder.length; ++i) {
            mp.put(inorder[i], i);
        }

        return dfs(preorder, inorder, mp, 0, 0, inorder.length - 1);
    }
}