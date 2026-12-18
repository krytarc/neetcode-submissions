class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();

        int maxScore = 0, top;
        for (int i = 0; i < heights.length; i++) {
            int height = heights[i]; 
            if (stack.isEmpty()) {
                stack.addLast(i);
                continue;
            }
            top = stack.peekLast();
            if (height > heights[top]) {
                stack.addLast(i);
                continue;
            }
            if (height < heights[top]) {
                while (!stack.isEmpty() && heights[stack.peekLast()] >= height) {
                    top = stack.pollLast();
                    int currentScore = heights[top] * (i - top);
                    maxScore = Math.max(maxScore, currentScore);
                }
                heights[top] = height;
                stack.addLast(top);
            }
            if (i == heights.length - 1) {
                stack.addLast(i);
            }
        }

        if (stack.isEmpty()) return maxScore;

        int i = stack.peekLast();
        while (!stack.isEmpty()) {
            top = stack.pollLast();
            int currentScore = heights[top] * (i - top + 1);
            maxScore = Math.max(maxScore, currentScore);
        }

        return maxScore;
    }
}
