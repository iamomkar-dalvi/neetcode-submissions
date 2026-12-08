class MinStack {

    int min = Integer.MAX_VALUE;
    Stack<Integer> st = new Stack<Integer>();
    Stack<Integer> minStack = new Stack<Integer>();
    public MinStack() {
        
    }
    
    public void push(int val) {
        if( minStack.isEmpty() || val <= minStack.peek())
        {
            minStack.push(val);
        }
        st.push(val);
    }
    
    public void pop() {
        if(st.peek().equals(minStack.peek()))
        {
            minStack.pop();
        }
        st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return this.minStack.peek();
    }
}
