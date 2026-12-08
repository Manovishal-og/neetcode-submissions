class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums)
            set.add(i);
        int length = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            int a = 0;
            if(!set.contains(nums[i] - 1)){
                int st = nums[i];
                while(set.contains(st)){
                    st++;
                    a++;
                }
            }
            length = Math.max(length , a);
        }
        return length;
    }
}
