class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int width = matrix[0].length;
        for (int[] row: matrix) {
            if (target < row[0]) return false;
            if (target > row[width-1]) continue;

            int left = 0, right = width - 1;

            while (left < right) {
                int mid = (left + right) / 2;
                if (row[mid] == target) return true;
                if (row[mid] < target) left = mid + 1;
                else right = mid;
            }
            if (row[left] == target) return true;
        }

        return false;
    }
}
