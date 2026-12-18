class MinStack {
    final int[] stack;
    int size = 0;

    public MinStack() {
        stack = new int[100000];
    }
    
    public void push(int val) {
        stack[size++] = val;
    }
    
    public void pop() {
        if (size == 0) return;
        size--;
    }
    
    public int top() {
        return stack[size-1];
    }
    
    public int getMin() {
        int minVal = Integer.MAX_VALUE;
        for (int i=0; i<size; i++) {
            minVal = Math.min(minVal, stack[i]);
        }
        return minVal;
    }
}
