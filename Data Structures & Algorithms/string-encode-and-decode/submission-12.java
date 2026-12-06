class Solution {

    public String encode(List<String> strs) {
        StringBuilder en = new StringBuilder();
        for(String str : strs)
            en.append(str).append('\u20AC');
        return en.toString();
    }

    public List<String> decode(String str) {
        List<String> lis = new ArrayList<>();
        int start = 0;
        for(int end = 0; end < str.length() ; end++){
            if(str.charAt(end) == '\u20AC'){
                lis.add(str.substring(start , end));
                start = end+1;
            }
        }

        return lis;

    }
}
