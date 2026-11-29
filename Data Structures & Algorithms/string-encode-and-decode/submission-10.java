class Solution {

    public String encode(List<String> strs) {
        StringBuilder en = new StringBuilder();
        for(String str : strs){
            en.append(str);
            en.append('\u20AC');
        }
        return en.toString();
    }

    public List<String> decode(String str) {
        List<String> st = new ArrayList<>();
        int j = 0;
        for(int i = 0 ; i < str.length() ; i++){
            if(str.charAt(i) == '\u20AC'){
                st.add(str.substring(j,i));
                j = i+1;
            }

        }
        return st;
    }
}
