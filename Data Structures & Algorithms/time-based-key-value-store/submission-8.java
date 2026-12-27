class TimeMap {
    public Map<String, TreeMap<Integer, String>> map;

    public TimeMap() {
        map = new TreeMap<String, TreeMap<Integer, String>>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key, new TreeMap<Integer, String>());
        map.get(key).put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        Map<Integer, String> currentMap = map.get(key);
        if (currentMap == null || currentMap.isEmpty()) return "";
        List<Integer> keys = new ArrayList<>(currentMap.keySet());
//System.out.println(keys);
        int left = 0, right = keys.size() - 1;
        while (left < right) {
            int mid = (left + right) / 2 + 1;
            int currentKey = keys.get(mid);
            if (timestamp == currentKey) return currentMap.get(currentKey);
            if (timestamp > currentKey) left = mid;
            else right = mid - 1;
        }
        int finalKey = keys.get(left);
  //      System.out.println(finalKey);
        return finalKey <= timestamp ? currentMap.get(finalKey) : "";
    }
}
