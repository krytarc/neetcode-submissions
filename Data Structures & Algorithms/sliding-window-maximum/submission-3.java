class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> queue = new ArrayDeque<>();

        int[] result = new int[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            while (!queue.isEmpty() && nums[queue.peekLast()] < nums[i]) {
                queue.pollLast();
            }
            queue.addLast(i);

            if (i >= k - 1) {
                int top = queue.peekFirst();
                result[i - k + 1] = nums[top];
                if (i - top + 1 == k) queue.pollFirst();
            }
        }

        return result;
    }
}
