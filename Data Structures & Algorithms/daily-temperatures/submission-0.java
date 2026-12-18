class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] answers = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            int temp = temperatures[i];

            while (true) {
                if (stack.isEmpty()) break;
                int top = stack.peekLast();
                if (temperatures[top] >= temp) break;
                stack.removeLast();
                answers[top] = i - top;
            }
            stack.addLast(i);
        }

        return answers;
    }
}
