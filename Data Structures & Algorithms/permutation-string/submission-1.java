class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        int[] fre1 = new int[26];
        int[] fre2 = new int[26];
        for(int i = 0 ; i < s1.length() ; i++) 
            fre1[s1.charAt(i) - 'a']++;

        boolean flag = false;
        int l = 0 ; 
        int r = 0;
        while(r < s1.length()){
            fre2[s2.charAt(r) - 'a']++;
            r++;
            if(Arrays.equals(fre1, fre2)) return true;
        }

        while(r < s2.length()){
            fre2[s2.charAt(l) - 'a']--;
            l++;
            fre2[s2.charAt(r) - 'a']++;
            r++;
            if(Arrays.equals(fre1, fre2)) return true;
        }
        return false;
        

        

        
    }
}
