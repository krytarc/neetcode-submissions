class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numbers = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            numbers.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            Integer x = target - nums[i];
            if (numbers.containsKey(x) && !numbers.get(x).equals(i)) {
                int[] ans = new int[]{numbers.get(x), i};
                Arrays.sort(ans);
                return ans;
            }
        }

        return new int[]{};
    }
}
