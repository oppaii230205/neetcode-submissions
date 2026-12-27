/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        Map<Node, Node> mp = new HashMap<>();

        Node cur = head;
        mp.put(cur, new Node(cur.val));

        while (cur.next != null) {
            mp.get(cur).random = cur.random; // point to original list

            Node nextNode = new Node(cur.next.val);
            mp.put(cur.next, nextNode);
            mp.get(cur).next = nextNode;
            cur = cur.next;
        }

        // Last element
        mp.get(cur).next = null;
        mp.get(cur).random = cur.random;

        // Second traversal to update random pointer
        cur = mp.get(head);

        while (cur != null) {
            cur.random = mp.get(cur.random);
            cur = cur.next;
        }

        return mp.get(head);
    }
}