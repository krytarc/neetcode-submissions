class Solution {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1, min = 0;
        
        if (nums[0] > nums[right])
        while (left < right) {
            int mid = (left + right) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] >= nums[0]) left = mid + 1;
            else right = mid;
        }
        min = left;

        left = 0; right = min - 1;
        while (left < right) {
            int mid = (left + right) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] > target) right = mid;
            else left = mid + 1;
        } 

        if (nums[left] == target) return left;

        left = min; right = nums.length - 1;
        while (left < right) {
            int mid = (left + right) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] > target) right = mid;
            else left = mid + 1;
        } 

        if (nums[left] == target) return left;

        return -1;
    }
}
