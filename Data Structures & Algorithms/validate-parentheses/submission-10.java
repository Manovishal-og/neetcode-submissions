class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(c == '[') st.push(c);
            else if(c == '(') st.push(c);
            else if(c == '{') st.push(c);
            else if(c == ']'){
                if(st.empty() || st.peek() != '[' ) return false;
                else st.pop();
            }
            else if(c == ')'){
                if(st.empty() || st.peek() != '(' ) return false;
                else st.pop();
            }
            else if(c == '}'){
                if(st.empty() || st.peek() != '{' ) return false;
                else st.pop();
            }
        }
        return st.empty();
    }
}
