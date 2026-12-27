class KthLargest {
    PriorityQueue<Integer> pq;
    int k;

    public KthLargest(int k, int[] nums) {
        pq = new PriorityQueue<>();
        this.k = k;

        for (int num : nums) {
            pq.add(num);
        }

        // remove first n - k elements
        for (int i = 0; i < nums.length - k; ++i) {
            pq.poll();
        }
    }
    
    // O(logn)
    public int add(int val) {
        // edge case
        if (pq.size() < this.k) {
            pq.add(val);
            return pq.peek();
        }

        if (val <= pq.peek()) {
            return pq.peek(); // do nothing
        }

        // remove + add + get
        pq.poll();
        pq.add(val);
    
        return pq.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */