class TimeMap {
    private HashMap<String, ArrayList<Pair<Integer, String>>> mp;

    private int lowerBound(ArrayList<Pair<Integer, String>> a, int timestamp) {
        int res = -1;

        int left = 0;
        int right = a.size() - 1;

        while (left <= right) {
            int mid = left + (right - left + 1) / 2;

            if (a.get(mid).getKey() >= timestamp) {
                res = mid;
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }

        return res;
    }


    public TimeMap() {
        this.mp = new HashMap<String, ArrayList<Pair<Integer, String>>>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!mp.containsKey(key)) {
            mp.put(key, new ArrayList<>());
        }
        mp.get(key).add(new Pair(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if (!mp.containsKey(key)) {
            return "";
        }

        int index = lowerBound(mp.get(key), timestamp);

        if (index != -1) {
            if (mp.get(key).get(index).getKey() == timestamp) {
                return mp.get(key).get(index).getValue();
            }
            else {
                if (index > 0) {
                    return mp.get(key).get(index - 1).getValue();
                }
                else {
                    return "";
                }
            }
        }
        else {
            return mp.get(key).get(mp.get(key).size() - 1).getValue();
        }
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */