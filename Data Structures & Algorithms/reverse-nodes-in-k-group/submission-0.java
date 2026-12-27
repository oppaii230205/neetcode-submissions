/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode getKthNode(ListNode node, int k) {
        while (node != null && k > 0) {
            node = node.next;
            --k;
        }

        return node;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (k == 1) {
            return head;
        }

        ListNode dummy = new ListNode(0, head);

        ListNode groupPrev = dummy;

        while (true) {
            ListNode kth = getKthNode(groupPrev, k);

            if (kth == null) {
                break;
            }
            ListNode groupNext = kth.next;
            System.out.println("kth value: " + kth.val);

            // reverse the group
            ListNode prev = kth.next; // normally, this would be 'null', but we want to connect to later group
            ListNode cur = groupPrev.next;

            while (cur != groupNext) {
                System.out.print(cur.val + " ");
                ListNode temp = cur.next;
                cur.next = prev;
                prev = cur;
                cur = temp;
            }
            System.out.println();

            // Connect with previous group
            ListNode temp = groupPrev.next; // save the first node in current group (will become the end)
            groupPrev.next = kth; // the last node in current group will be the start
            groupPrev = temp;
        }

        return dummy.next;
    }
}