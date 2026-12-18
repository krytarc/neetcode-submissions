class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int pPtr = 0, sPtr = numbers.length - 1;

        while (pPtr < sPtr) {
            if (numbers[pPtr] + numbers[sPtr] == target) {
                return new int[]{pPtr+1, sPtr+1};
            }
            if (numbers[pPtr] + numbers[sPtr] < target) {
                pPtr++;
                continue;
            }
            sPtr--;
        }
        return new int[1];
    }
}
