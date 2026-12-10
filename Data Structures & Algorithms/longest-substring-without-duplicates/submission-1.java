class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] count = new int[128];
        int t = 0;
        int le = 0;
        int l = 0;
        for(int r = 0 ; r < s.length() ; r++){
            count[s.charAt(r)]++;
            while(count[s.charAt(r)] > 1){
                count[s.charAt(l)]--;
                l++;
                t--;
            }
            t++;
            le = Math.max(le , t);
        }
        return le;
    }
}
