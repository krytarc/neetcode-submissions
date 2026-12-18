class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Map<Integer, Integer> indices = new HashMap<>();
        for (int i = 0; i < position.length; i++) {
            indices.put(position[i], i);
        }
        Arrays.sort(position);

        int score = 0, ptr = position.length-1;
        double actTime = 0;
        
        while (ptr >= 0) {
            int speedPtr = indices.get(position[ptr]);

            double timeToTarget = (double) (target - position[ptr]) / speed[speedPtr];
            if (timeToTarget > actTime) {
                score++;
                actTime = timeToTarget;
            } 
            ptr--;
        }

        return score;
    }
}
