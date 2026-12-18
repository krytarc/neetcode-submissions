class Solution {
    public int trap(int[] height) {
        if (height.length < 3) return 0;

        int lPtr = 0, rPtr = height.length - 1;
        int maxHeight = Math.min(height[lPtr], height[rPtr]);
        int score = maxHeight * (rPtr - lPtr - 1);
        int maxLeft = height[lPtr], maxRight = height[rPtr];

        while (lPtr < rPtr - 1) {
            if (height[rPtr] < height[lPtr]) {
                int newHeight = height[rPtr - 1];
                if (newHeight <= maxRight) {
                    score -= newHeight;
                } else {
                    score -= maxRight;
                    int newMaxHeight = Math.min(newHeight, maxLeft);
                    score += (newMaxHeight - maxHeight) * (rPtr - lPtr - 2);
                    maxHeight = newMaxHeight;
                    maxRight = newHeight;
                }
                rPtr--;
                continue;
            }
            int newHeight = height[lPtr + 1];
            if (newHeight <= maxLeft) {
                score -= newHeight;
            } else {
                score -= maxLeft;
                int newMaxHeight = Math.min(newHeight, maxRight);
                score += (newMaxHeight - maxHeight) * (rPtr - lPtr - 2);
                maxHeight = newMaxHeight;
                maxLeft = newHeight;
            }
            lPtr++;
        }

        return score;
    }
}
