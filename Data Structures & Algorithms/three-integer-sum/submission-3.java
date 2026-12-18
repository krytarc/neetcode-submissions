class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> answers = new ArrayList<>();
        Map<Integer, Integer> counter = new HashMap<>();
        
        Arrays.sort(nums);
        for (int num: nums) {
            counter.putIfAbsent(num, 0);
            counter.put(num, counter.get(num)+1);
        }

        for (int j = 0; j < nums.length; j++) {
            if (j > 0 && nums[j-1] == nums[j]) continue;
            for (int i = j+1; i < nums.length; i++) {
                if (i > j+1 && nums[i-1] == nums[i]) continue;
                int x = 0 - nums[i] - nums[j];
                if (x < nums[i] || x < nums[j]) continue;

                if (counter.containsKey(x)) {
                    if (nums[i] == x && counter.get(x) < 2) continue;
                    if (nums[j] == x && counter.get(x) < 2) continue;
                    if (nums[i] == x && nums[j] == x && counter.get(x) < 3) continue;
                    answers.add(new ArrayList<Integer>(Arrays.asList(nums[i], nums[j], x)));
                }
            }
        }

        return answers;
    }
}
