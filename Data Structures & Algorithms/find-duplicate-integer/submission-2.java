class Solution {
    public int findDuplicate(int[] nums) {
        int min = 1, max = nums.length;

        while (min <= max) {
            boolean foundMin = false, foundMax = false;
            for (int num: nums) {
                if (num == min && foundMin) return num;
                if (num == min) foundMin = true; 
                if (num == max && foundMax) return num;
                if (num == max) foundMax = true; 
            }
            min++;
            max--;
        }
        return 0;
    }
}
