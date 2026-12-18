class Solution {
    public int maxArea(int[] heights) {
        int maxScore = 0, lPtr = 0, rPtr = heights.length - 1;

        while (lPtr < rPtr) {
            int currentScore = (rPtr- lPtr) *Math.min(heights[lPtr], heights[rPtr]);
            maxScore = Math.max(maxScore, currentScore);
            if (heights[lPtr] < heights[rPtr]) {
                lPtr++;
                continue;
            }
            rPtr--;
        }
        return maxScore;
    }
}
