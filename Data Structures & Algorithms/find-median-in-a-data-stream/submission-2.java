// Method 2: Max Heap - Min Heap
// 2 Heaps: Small Heap implements Max Heap, Large Heap implements Min Heap
// Heaps should have approximate equal size. (diff == 0 || diff == 1)
// All values in small heap <= all values in max heap
class MedianFinder {
    private PriorityQueue<Integer> smallHeap;
    private PriorityQueue<Integer> largeHeap;

    public MedianFinder() {
        smallHeap = new PriorityQueue<>((a, b) -> b - a);
        largeHeap = new PriorityQueue<>((a, b) -> a - b);
    }
    
    public void addNum(int num) {
        // edge case
        if (smallHeap.isEmpty()) {
            smallHeap.add(num);
            return;
        }
        else if (largeHeap.isEmpty()) {
            if (num >= smallHeap.peek()) {
                largeHeap.add(num);
            }
            else {
                largeHeap.add(smallHeap.poll());
                smallHeap.add(num);
            }
            return;
        }

        // small <= left
        if (num > largeHeap.peek()) {
            largeHeap.add(num);
        }
        else {
            smallHeap.add(num);
        }

        // equal in size
        if (smallHeap.size() > largeHeap.size() + 1) {
            largeHeap.add(smallHeap.poll());
        }
        if (largeHeap.size() > smallHeap.size() + 1) {
            smallHeap.add(largeHeap.poll());
        }
    }
    
    public double findMedian() {
        if ((smallHeap.size() + largeHeap.size()) % 2 == 0) {
            return (double)(smallHeap.peek() + largeHeap.peek()) / 2;
        }
        else {
            if (smallHeap.size() > largeHeap.size()) {
                return smallHeap.peek();
            }
            else {
                return largeHeap.peek();
            }
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */