class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = Arrays.stream(nums)
                        .boxed()
                        .collect(Collectors.toSet());

        int maxScore = 0;
        for (int num: nums) {
            if (set.contains(num-1)) continue;
            int current = num + 1, score = 1;
            while(set.contains(current)) {
                current++;
                score++;
            }
            maxScore = Math.max(maxScore, score);
        }
        return maxScore;
    }
}
