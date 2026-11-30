class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int c = 0;
        for(int i : nums)
            set.add(i);
        
        int longest = 0;
        for(int n : set){
            if(!set.contains(n-1)){
                int length = 1;
                while(set.contains(n + length))
                    length++;
                longest = Math.max(length , longest);
            }
        }
        return longest;
    }
}
