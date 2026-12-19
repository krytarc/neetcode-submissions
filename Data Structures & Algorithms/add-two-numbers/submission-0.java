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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode headGuard = new ListNode(-1);
        ListNode current = headGuard;

        int nextNodeBonus = 0;
        while (nextNodeBonus > 0 || l1 != null || l2 != null) {
            int sum = nextNodeBonus;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            nextNodeBonus = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;
        }

        return headGuard.next; 
    }
}
