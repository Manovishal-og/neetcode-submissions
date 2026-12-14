class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(String s : tokens){
            if(s.equals("+")){
                int a = st.pop();
                int  sum = a + st.pop();
                st.push(sum); 
            }
            else if(s.equals("*")){
                int a = st.pop();
                int sum = a * st.pop();
                st.push(sum); 
            }
            else if(s.equals("-")){
                int a = st.pop();
                int sum = st.pop() - a;
                st.push(sum); 
            }
            else if(s.equals("/")){
                int a = st.pop();
                int sum =  st.pop() / a ;
                st.push(sum); 
            }
            else
                st.push(Integer.parseInt(s));

        }
        return st.peek();
    }
}
