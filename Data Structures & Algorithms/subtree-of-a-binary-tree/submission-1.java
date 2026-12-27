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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return backtrack(root, subRoot, subRoot);
    }

    public boolean backtrack(TreeNode root, TreeNode subRoot, TreeNode initSubRoot) {
        if (root == null && subRoot == null) {
            return true;
        }
        else if (root == null) {
            return false;
        }
        else if (subRoot == null) {
            return false;
        }

        // if found, continue searching this tree
        if (root.val == subRoot.val) {
            boolean left = backtrack(root.left, subRoot.left, initSubRoot);
            boolean right = backtrack(root.right, subRoot.right, initSubRoot);

            if (left && right) {
                return true;
            }

            // if both left & right do not satisfied, it DOES NOT mean that we can return FALSE here
            // still need to check both left & right subtree whether contains the target subRoot
        }
        
        // guard clause
        // this means the code below only run in 2 cases:
        // 1. root.val != subRoot.val (easy to understand)
        // 2. root.val == subRoot.val, but it's not the target initSubRoot tree, so we need to continue check the left & right subtrees (the 'root' and 'subRoot' is same object here)
        // this can prevent the descendant nodes of the tree in case 2 to continue searching initSubRoot in their left & right subtree. We know it's descendant because it's not the start of finding process (subRoot != initSubRoot). Don't worry, the root of the descendant will start new search (case 2) 
        if (subRoot != initSubRoot) {
            return false;
        }

        // ask whether the left or right subtree contains the initSubRoot
        boolean left = backtrack(root.left, initSubRoot, initSubRoot);
        boolean right = backtrack(root.right, initSubRoot, initSubRoot);
        
        if (left || right) {
            return true;
        }
        return false;
    }
}