class MinStack {
    Stack<Integer> s;
    PriorityQueue<Integer> pq=new PriorityQueue<>();
    public MinStack() {
        s=new Stack<>();
    }
    
    public void push(int value) {
        s.push(value);
        pq.offer(value);
    }
    
    public void pop() {
        int ele=s.pop();
        pq.remove(ele);
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        return pq.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */