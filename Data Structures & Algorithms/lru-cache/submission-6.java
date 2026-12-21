class LRUCache {

    static class Node {
        int key, value;
        Node prev = null, next = null;

        public Node(int key, int val) {
            this.key = key;
            this.value = val;
        }
    }

    Node head, tail;
    int cap;
    Map<Integer, Node> hash;

    public LRUCache(int capacity) {
        cap = capacity;
        hash = new HashMap<>();
    }
    
    public int get(int key) {
        if (!hash.containsKey(key)) {
            return -1;
        }

        Node node = hash.get(key);
        rotate(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if (!hash.containsKey(key)) {
            if (hash.size() == cap) {
                hash.remove(tail.key);
                if (head == tail) {
                    head = null;
                    tail = null;
                } else {
                    tail = tail.prev;
                    tail.next = null;
                }
            }
            Node newNode = new Node(key, value);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                head.prev = newNode;
                newNode.next = head;
                head = newNode;
            }
            hash.put(key, newNode);
        } else {
            Node node = hash.get(key);
            node.value = value;
            rotate(node);
        }
    }


    public void rotate(Node node) {
        if (node == head) return;
        if (node == tail) {
            node.prev.next = null;
            tail = node.prev;
        } else {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        node.next = head;
        node.prev = null;
        head.prev = node;
        head = node;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.value + " ");
            current = current.next;
        }
        System.out.println();
    }
}
