class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Arrays.stream(piles).max().orElse(0);
        int left = 1, right = max;
        while (left < right) {
            int mid = (left + right) / 2;
            boolean possible = possibleToEat(piles, mid, h);
            if (possible) right = mid;
            else left = mid + 1;
        }
        return (int) left;
    }

    private boolean possibleToEat(int[] piles, int k, int h) {
        int sum = 0;
        for (int pile: piles) {
            sum += (int) Math.ceil((double) pile / k);
            if (sum > h) return false;
        }
        if (sum > h) return false;
        return true;
    }
}
