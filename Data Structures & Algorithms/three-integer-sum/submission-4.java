class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        Map<Integer, Integer> lastIndex = new HashMap<>();
        List<List<Integer>> answers = new ArrayList<>(); 

        for (int i = nums.length-1; i >= 0; i--) {
            lastIndex.putIfAbsent(nums[i], i);
        }

        for (int j = 0; j < nums.length-1; j++) {
            if (j > 0 && nums[j-1] == nums[j]) continue;
            for (int i = j+1; i < nums.length-1; i++) {
                if (i > j+1 && nums[i-1] == nums[i]) continue;

                int x = 0 - nums[i] - nums[j];
                if (!lastIndex.containsKey(x)) continue;
                int lastIdx = lastIndex.get(x);
                if (lastIdx <= i) continue;

                answers.add(new ArrayList<Integer>(Arrays.asList(nums[i], nums[j], x)));
            }
        }
        return answers;
    }
}
