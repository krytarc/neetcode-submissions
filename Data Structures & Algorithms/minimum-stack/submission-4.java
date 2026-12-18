class MinStack {
    final int[] stack;
    final int[] minStack;
    int size = 0;

    public MinStack() {
        stack = new int[30000];
        minStack = new int[30000];
    }
    
    public void push(int val) {
        int prevMin = size == 0 ? Integer.MAX_VALUE : minStack[size-1];
        size++;
        stack[size-1] = val;
        minStack[size-1] = Math.min(val, prevMin);

    }
    
    public void pop() {
        if (size == 0) return;
        size--;
    }
    
    public int top() {
        return stack[size-1];
    }
    
    public int getMin() {
        return minStack[size-1];
    }
}
