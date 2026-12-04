class MinStack {
 
    Stack<Integer> st;
    Stack<Integer> mst;

    public MinStack() {

    st = new Stack<>();
    mst = new Stack<>();    
    }
    
    public void push(int value) {
        
        st.push(value);
        if(mst.isEmpty() || value<=mst.peek()){
            mst.push(value);
        } 
    }
    
    public void pop() {  

        int val = st.pop(); 
        if(mst.peek()==val){
            mst.pop();
        }
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return mst.peek();
    }
}
