class MinStack {
    List<Integer> stack;

    public MinStack() {
        stack = new LinkedList<>();
    }
    
    public void push(int val) {
        stack.add(val);
    }
    
    public void pop() {
        if (stack.isEmpty()) return;
        stack.removeLast();
    }
    
    public int top() {
        return stack.getLast();
    }
    
    public int getMin() {
        return Collections.min(stack);
    }
}
