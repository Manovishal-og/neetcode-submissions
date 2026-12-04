class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;
        while(l < r){
            if(
                alphanum(s.charAt(l)) &&
                alphanum(s.charAt(r)) &&
                Character.toLowerCase(s.charAt(l)) ==      Character.toLowerCase(s.charAt(r)) 
            ){
                l++;
                r--;
            }
            else if(!alphanum(s.charAt(l)))
                l++;
            else if(!alphanum(s.charAt(r)))
                r--;
            else 
                return false;
        }
        return true;
    }


private boolean alphanum(char c) {
    return (c >= 'A' && c <= 'Z') || 
           (c >= 'a' && c <= 'z') || 
           (c >= '0' && c <= '9');
}
}
