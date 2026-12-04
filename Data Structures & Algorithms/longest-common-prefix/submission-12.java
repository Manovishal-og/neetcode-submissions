class Solution {
    public String longestCommonPrefix(String[] strs) {
        String st = strs[0];
        for(String str : strs){
            int j = 0;
            while(j < str.length() && j < st.length() && st.charAt(j) == str.charAt(j)) j++;
            st = st.substring(0,j);
        }
        return st;
    }
}