class LRUCache {
    class Node {
        private int key;
        private int val;
        private Node prev;
        private Node next;

        public Node() {
            key = val = 0;
            prev = next = null;
        }

        public Node(int key, int val) {
            this.key = key;
            this.val = val;
            prev = next = null;
        }

        public Node(int key, int val, Node prev, Node next) {
            this.key = key;
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }

    private int capacity;
    private int size;
    private Map<Integer, Node> mp;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        mp = new HashMap<>();
        head = null;
        tail = null;
    }

    private void deleteNode(Node node) {
        if (node == head && node == tail) {
            head = tail = null;
            return;
        }

        if (node == head) {
            head = head.next;
            head.prev = null;
            return;
        }

        if (node == tail) {
            tail = tail.prev;
            tail.next = null;
            return;
        }
        
        node.prev.next = node.next;
        node.next.prev = node.prev;

        // delete node; // if in C++

    }

    private Node addNode(int key, int val) {
        Node node = new Node(key, val);
        if (head == null && tail == null) {
            head = tail = node;
            return node;
        }

        tail.next = node;
        node.prev = tail;
        tail = node;

        return node;
    }
    
    public int get(int key) {
        if (!mp.containsKey(key)) {
            return -1;
        }

        // TODO: delete + add again
        int value = mp.get(key).val;
        deleteNode(mp.get(key));
        Node node = addNode(key, value);
        mp.put(key, node);

        return value;
    }
    
    public void put(int key, int value) {
        if (mp.containsKey(key)) {
            deleteNode(mp.get(key));
            Node node = addNode(key, value);
            mp.put(key, node);
        }
        else {
            if (size == capacity) {
                mp.remove(head.key);
                deleteNode(head);
            }
            else {
                ++size;
            }
            Node node = addNode(key, value);
            mp.put(key, node);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */