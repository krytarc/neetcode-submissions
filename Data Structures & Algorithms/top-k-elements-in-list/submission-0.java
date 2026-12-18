class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counter = new HashMap<>();

        for (int num: nums) {
            counter.putIfAbsent(num, 0);
            counter.put(num, counter.get(num) + 1);
        }

        return counter.entrySet().stream()
                    .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                    .limit(k)
                    .mapToInt(Map.Entry::getKey)
                    .toArray();


                    
    }
}
