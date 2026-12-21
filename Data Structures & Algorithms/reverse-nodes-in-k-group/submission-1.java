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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode guardHead = new ListNode(-1, head);
        ListNode current = guardHead, currentSegment = guardHead;
        int ctr = 0;

        while (head != null) {
            ctr++;

            currentSegment.next = head;
            currentSegment = currentSegment.next;
            head = head.next;

            if (ctr < k) continue;
            ctr = 0;

            ListNode tmp1 = current.next, tmp2 = currentSegment.next;
            currentSegment.next = null;
            ListNode reversed = reverse(current.next);
            current.next = reversed;
            current = tmp1;
            currentSegment = tmp1;
            current.next = tmp2;
        }

        return guardHead.next;
    }

    public ListNode reverse(ListNode head) {
        Deque<ListNode> stack = new ArrayDeque<>();
        ListNode headGuard = new ListNode(-1);
        ListNode current = headGuard;
        
        while (head != null) {
            stack.addLast(head);
            head = head.next;
        }
        while (!stack.isEmpty()) {
            ListNode tmp = stack.pollLast();
            current.next = tmp;
            current = current.next;
        }
        current.next = null;
        return headGuard.next;
    }
}
