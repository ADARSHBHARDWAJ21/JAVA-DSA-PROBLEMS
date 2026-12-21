class MyStack {
    // Declare and initialize the queue
    private Queue<Integer> q = new LinkedList<>();

    public MyStack() {
        
    }
    
    public void push(int x) {
        q.add(x);
    }
    
    public int pop() {
        for (int i = 1; i <= q.size() - 1; i++) {
            q.add(q.remove());
        }
        int val = q.peek();
        q.remove();
        return val;
    }
    
    public int top() {
        for (int i = 1; i <= q.size() - 1; i++) {
            q.add(q.remove());
        }
        int val = q.peek();
        q.add(q.remove());
        return val;
    }
    
    public boolean empty() {
        return q.size() == 0;
    }
}

