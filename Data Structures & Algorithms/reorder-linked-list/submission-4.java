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
    public void reorderList(ListNode head) {
        Deque<ListNode> stack = new ArrayDeque<>();

        ListNode current = head;        

        while (current != null) {
            stack.addLast(current);
            current = current.next;
        }

        boolean pickFromStack = true;
        current = head.next;
        while (current != stack.peekLast()) {
            if (pickFromStack) {
                head.next = stack.pollLast();
            } else {
                head.next = current;
                current = current.next;
            }
            pickFromStack ^= true;
            head = head.next;
        }
        head.next = current;
        head = head.next;
        if (head != null) head.next = null;
    }
}
