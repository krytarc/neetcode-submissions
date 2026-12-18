class Solution {
    public int[] productExceptSelf(int[] nums) {
        if (nums.length == 0) {
            return new int[0];
        }

        int[] answer = new int[nums.length];
        int zeroCount = 0;
        for (int i: nums) {
            if (i == 0) zeroCount++;
        }
        if (zeroCount > 1) {
            return answer;
        } 

        int num0 = 1, zeroPosition = -1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == 0) {
                zeroPosition = i;
                continue;
            }
            num0 *= nums[i];
        }

        if (zeroCount == 1) {
            if (nums[0] == 0) {
                answer[0] = num0;
                return answer;
            }
            answer[zeroPosition] = nums[0] * num0;
            return answer;
        }

        answer[0] = num0;
        for (int i = 1; i < nums.length; i++) {
            answer[i] = answer[i-1] / nums[i] * nums[i-1];
        }        
        return answer;
    }
}  
