class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] count = new int[128];
        int left = 0;
        int res = 0;
        for(int r = 0 ; r < s.length() ; r++){
            count[s.charAt(r)]++;
            while(count[s.charAt(r)] > 1){
                count[s.charAt(left)]--;
                left++;
            }
            res = Math.max(r - left + 1 , res);
        }
        return res;
    }
}
