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
    int sizeOfList(ListNode* head) {
        int len = 0;

        while (head) {
            ++len;
            head = head->next;
        }

        return len;
    } 

    void deleteNode(ListNode*& head, ListNode* deleteNode) {
        if (deleteNode == head) {
            head = head->next;

            delete deleteNode;
            deleteNode = nullptr;
            return;
        }

        ListNode* curr = head;

        while (curr->next != deleteNode) {
            curr = curr->next;
        }

        curr->next = deleteNode->next;
        delete deleteNode;
        deleteNode = nullptr;
    }

    ListNode* removeNthFromEnd(ListNode* head, int n) {
        int length = sizeOfList(head);

        ListNode* curr = head;
        for (int i = 0; i < length - n; ++i) {
            curr = curr->next;
        }

        deleteNode(head, curr);

        return head;
    }
};
