class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] count = new int[128];
        int l = 0;
        int len = 0;
        for(int r = 0 ; r < s.length() ; r++){
                count[s.charAt(r)]++;
                
                while(count[s.charAt(r)] > 1){
                    count[s.charAt(l)]--;
                    l++;
                }
                len = Math.max(len , r- l + 1);
            
        }
        return len;
    }
}
