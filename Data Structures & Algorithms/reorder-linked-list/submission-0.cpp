/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */

class Solution {
public:
    ListNode* getTailAndModify(ListNode* head) {
        ListNode* trav = head;

        while (trav->next->next != nullptr) {
            trav = trav->next;
        }

        ListNode* tail = trav->next;
        trav->next = nullptr;
        return tail;
    }

    void reorderList(ListNode* head) {
        ListNode* trav = head;

        while (trav != nullptr && trav->next != nullptr) {
            ListNode* tail = getTailAndModify(trav);
            ListNode* next = trav->next;

            trav->next = tail;
            tail->next = next;
            trav = next;
        }
    }
};
