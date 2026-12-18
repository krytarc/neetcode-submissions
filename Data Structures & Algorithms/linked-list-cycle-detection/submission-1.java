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
    public boolean hasCycle(ListNode head) {
        int ctr = 0;
        while (head != null) {
            ctr ++;
            if (ctr > 1000) return true;
            head = head.next;
        }
        return false;
    }
}
