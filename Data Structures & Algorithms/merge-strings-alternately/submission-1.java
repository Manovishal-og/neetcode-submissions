class Solution {
    public String mergeAlternately(String word1, String word2) {
        int a = 0;
        int b = 0;
        StringBuilder st = new StringBuilder();
        while(a < word1.length() && b < word2.length()){
            st.append(word1.charAt(a));
            st.append(word2.charAt(b));
            a++;
            b++;
        }

        if(a < word1.length())
            st.append(word1.substring(a , word1.length()));
        
        if(b < word2.length())
            st.append(word2.substring(b , word2.length()));
        
        return st.toString();

    }
}