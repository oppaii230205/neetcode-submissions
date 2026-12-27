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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode res = new ListNode();
        ListNode cur = res;

        ListNode prevMin = null;

        while (true) {
            ListNode min = new ListNode(Integer.MAX_VALUE);

            for (int i = 0; i < lists.length; ++i) {
                if (lists[i] != null && lists[i] == prevMin) {
                    lists[i] = lists[i].next;
                }

                if (lists[i] != null && lists[i].val < min.val) {
                    min = lists[i];
                }
            }

            if (min.val == Integer.MAX_VALUE) {
                break;
            }

            // System.out.println(min.val);
            cur.next = new ListNode(min.val);
            cur = cur.next;
            prevMin = min;
        }

        return res.next;
    }
}