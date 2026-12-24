class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Arrays.stream(piles).max().orElse(0);
        long left = 1, right = (long) Math.ceil(max * (double) piles.length);
        while (left < right) {
            long mid = (left + right) / 2;
            boolean possible = possibleToEat(piles, mid, h);
            if (possible) right = mid;
            else left = mid + 1;
        }
      //  System.out.println("test2");
        return (int) left;
    }

    private boolean possibleToEat(int[] piles, long k, int h) {
// System.out.println("\n" + k);
        int sum = 0;
        for (int pile: piles) {
            sum += (int) Math.ceil((double) pile / k);
            if (sum > h) return false;
           // System.out.print(Math.ceil((double) pile / k) + " (" + sum + ") ");
        }
        if (sum > h) return false;
        return true;
    }
}
