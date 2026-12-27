class MinStack {
    class Element {
        private int val;
        private Element next;
        private Element min;

        public Element(int val) {
            this.val = val;
            next = null;
            min = null;
        }

        public Element(int val, Element next, Element min) {
            this.val = val;
            this.next = next;
            this.min = min;
        }
    }

    Element head;
    Element min;

    public MinStack() {
        head = null;
        min = null;
    }
    
    public void push(int val) {
        Element el = new Element(val);

        // push
        if (head == null) {
            head = el;
        }
        else {
            el.next = head;
            head = el;
        }

        // update
        el.min = min; // min up until now

        if (min == null || el.val < min.val) { 
            min = el; // update for later push
        }
    }
    
    public void pop() {
        min = head.min;
        head = head.next;
    }
    
    public int top() {
        return head.val;
    }
    
    public int getMin() {
        return min.val;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */