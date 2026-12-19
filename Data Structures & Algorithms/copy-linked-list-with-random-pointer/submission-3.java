/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> oldToNew = new HashMap<>();
        Node headGuard = new Node(-1);
        Node current = headGuard;

        while (head != null) {
            if (oldToNew.containsKey(head)) {
                current.next = oldToNew.get(head);
            } else {
                current.next = new Node(head.val);
                oldToNew.put(head, current.next);
            }
            current = current.next;

            if (head.random != null) {
                if (oldToNew.containsKey(head.random)) {
                    current.random = oldToNew.get(head.random);

                } else {
                    current.random = new Node(head.random.val);
                    oldToNew.put(head.random, current.random);
                }
            }

            head = head.next;
        }
        return headGuard.next;
    }
}
