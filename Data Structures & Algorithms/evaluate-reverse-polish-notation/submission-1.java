class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token: tokens) {
            switch (token) {
                case "+":
                    int a = stack.pollLast();
                    int b = stack.pollLast();
                    stack.add(b + a);
                    continue;
                case "-":
                    a = stack.pollLast();
                    b = stack.pollLast();
                    stack.add(b - a);
                    continue;
                case "*":
                    a = stack.pollLast();
                    b = stack.pollLast();
                    stack.add(b * a);
                    continue;
                case "/":
                    a = stack.pollLast();
                    b = stack.pollLast();
                    stack.add(b / a);
                    continue;
            }
                int intValue = Integer.parseInt(token);
                stack.add(intValue);
        }
        return stack.peekLast();
    }
}
