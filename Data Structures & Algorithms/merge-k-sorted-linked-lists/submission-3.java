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
        ListNode headGuard = new ListNode(-1);
        ListNode current = headGuard;

        while (true) {
            ListNode best = new ListNode(Integer.MAX_VALUE);
            int bestIdx = -1;
            boolean isEmpty = true;
            for(int i = 0; i < lists.length; i++) {
                ListNode head = lists[i];
                if (head == null) continue;
                isEmpty = false;
                if (head.val < best.val) {
                    best = head;
                    bestIdx = i;
                }
            }
            if (isEmpty) break;

            current.next = best;
            current = current.next;
            lists[bestIdx] = best.next;
        }

        return headGuard.next;
    }
}
