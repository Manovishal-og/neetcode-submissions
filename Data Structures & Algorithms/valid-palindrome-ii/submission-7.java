class Solution {
    public boolean validPalindrome(String s) {
        int a = 0;
        int b = s.length() - 1;

        while(a < b){
            if(s.charAt(a) != s.charAt(b)){
                return isPa(s,a, b-1) || isPa(s , a+1 , b);
            }
            else{
                a++;
                b--;
            }

        }
        return true;

    }

    private boolean isPa(String s , int a , int b){

        while(a < b){
            if(s.charAt(a) != s.charAt(b))
                return false;
            a++;
            b--;
        }
        return true;
    }
}