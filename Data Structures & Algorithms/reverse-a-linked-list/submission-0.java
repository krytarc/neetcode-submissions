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
    public ListNode reverseList(ListNode head) {
        ListNode newHead;
        Deque<ListNode> stack = new ArrayDeque<>();


        while(head != null) {
            stack.addLast(head);
            head = head.next;
        }

        if (stack.isEmpty()) return null;
        newHead = stack.pollLast();
        ListNode current = newHead;

        while(!stack.isEmpty()) {
            current.next = stack.pollLast();
            current = current.next;
        }
        current.next = null;

        System.out.println("test");
        return newHead;
    }
}
