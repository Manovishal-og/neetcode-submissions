class Solution {
    public int characterReplacement(String s, int k) {
        int[] map = new int[26];
        int len = 0;
        int l = 0;
        int maxf = 0;
        for(int r = 0 ; r < s.length() ; r++){
            map[s.charAt(r) - 'A']++;
            maxf = Math.max(maxf ,map[s.charAt(r) - 'A'] );
            while(r - l + 1 - maxf > k){
                map[s.charAt(l) - 'A']--;
                l++;
                for(int i : map) maxf = Math.max(maxf , i);
            }
            len = Math.max(len , r - l + 1);
        }
        return len;
    }
}
