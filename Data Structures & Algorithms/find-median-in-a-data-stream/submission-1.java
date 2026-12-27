// Method 1: Maintain order list
class MedianFinder {
    private ArrayList<Integer> nums;

    private int findInsertedPosition(int num) { // lower_bound
        int res = -1;
        int left = 0;
        int right = nums.size() - 1;
        
        while (left <= right) {
            int mid = left + (right - left + 1) / 2;

            if (nums.get(mid) >= num) {
                res = mid;
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }

        return res;
    }

    public MedianFinder() {
        nums = new ArrayList<>(100);
    }
    
    // O(n) + O(logn) = O(n)
    public void addNum(int num) {
        if (nums.isEmpty()) {
            nums.add(num);
            return;
        }

        int pos = this.findInsertedPosition(num);

        if (pos == -1) {
            nums.add(num);
            return;
        }

        nums.add(pos, num);
    }
    
    // O(1)
    public double findMedian() {
        int index = nums.size() / 2;

        if (nums.size() % 2 == 0) {
            return (double)(nums.get(index - 1) + nums.get(index)) / 2;
        }
        else {
            return (double)nums.get(index);
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */