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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode guardHead = new ListNode(-1, head);

        int size = 0;
        ListNode current = head;

        while (current != null) {
            size++;
            current = current.next;
        }
        size -= n;

        current = guardHead;
        while (size > 0) {
            size--;
            current = current.next;
        }

        if (current == guardHead) return head.next;
        if (current.next.next == null) {
            current.next = null;
        } else {
            current.next = current.next.next;
        }
        return head;
    }
}
