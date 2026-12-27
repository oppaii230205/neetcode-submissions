/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        // BFS: tuple of 3 value: (root, left, right)
        StringBuilder sb = new StringBuilder();

        Queue<TreeNode> q = new LinkedList<>();

        if (root != null) {
            q.add(root);
        }
        
        while (!q.isEmpty()) {
            TreeNode cur = q.poll();

            sb.append(',');

            if (cur.val == Integer.MAX_VALUE) {
                sb.append('N');
                continue;
            }

            sb.append(String.valueOf(cur.val));

            if (cur.left != null) {
                q.add(cur.left);
            }
            else {
                q.add(new TreeNode(Integer.MAX_VALUE));
            }

            if (cur.right != null) {
                q.add(cur.right);
            }
            else {
                q.add(new TreeNode(Integer.MAX_VALUE));
            }
        }

        return sb.delete(0, 1).toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data.length() == 0) {
            return null;
        }

        List<String> arr = Arrays.stream(data.split(",")).toList();
        // System.out.println(arr);

        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.valueOf(arr.get(0)));
        q.add(root);
        int i = 1;
        
        while (i < arr.size()) {
            TreeNode parent = q.poll();

            // left child
            if (arr.get(i).compareTo("N") != 0) {
                // System.out.println("left " + arr.get(i));
                parent.left = new TreeNode(Integer.valueOf(arr.get(i)));
                q.add(parent.left);
                i++;
            }
            else {
                parent.left = null;
                i++;
            }

            // right child
            if (arr.get(i).compareTo("N") != 0) {
                // System.out.println("right " + arr.get(i));
                parent.right = new TreeNode(Integer.valueOf(arr.get(i)));
                q.add(parent.right);
                i++;
            }
            else {
                parent.right = null;
                i++;
            }
        }

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));