class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int sum = 0;
        for(String c : operations){
            if(c.equals("+")){
                int a = st.pop();
                int b = st.peek() + a;
                st.push(a);
                st.push(b);
            }
            else if(c.equals("C")){
                st.pop();
            }
            else if(c.equals("D")){
                int a =  st.peek() * 2;
                st.push(a);

            }
            else
                st.push(Integer.parseInt(c));
        }
        for(int a : st) sum += a;
        return sum;
    }
}