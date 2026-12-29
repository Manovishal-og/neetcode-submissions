class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] fre = new int[128];
        int len = 0;
        int l = 0;
        for(int r = 0 ; r < s.length() ; r++){
            fre[s.charAt(r)]++;
            while(fre[s.charAt(r)] > 1){
                fre[s.charAt(l)]--;
                l++;
            }
            len = Math.max(len , r - l + 1);
        }
        return len;
    }
}
