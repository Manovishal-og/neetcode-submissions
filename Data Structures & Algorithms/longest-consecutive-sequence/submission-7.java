class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums)
            set.add(i);
        int len = 0;
        for(int i : nums){
            int length = 0;
            if(!set.contains(i-1)){
                while(set.contains(i++)) length++;
            }
            len = Math.max(len , length);
        }
        return len;
    }
}
