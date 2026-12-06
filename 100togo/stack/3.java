class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        // use index to calculate days 
        
        int n = temperatures.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];

        for(int i=n-1;i>=0;i--){
           
           int val = temperatures[i];
           
           while(!st.isEmpty() && temperatures[st.peek()]<=val){
            st.pop(); 
           }
          
          if(st.isEmpty()) ans[i]=0;
          else {
            ans[i] = st.peek()-i;
          }

          st.push(i);
          
           
        }

        return ans;
    }
}