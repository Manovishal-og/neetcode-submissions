class Solution {
    public List<Integer> findClosestElements(int[] nums, int k, int x) {
        int l = 0;
        int r = nums.length - 1;
        while(r - l + 1 > k){
            if(Math.abs(nums[l] - x) < Math.abs(nums[r] - x))
                r--;
            else if(Math.abs(nums[l] - x) == Math.abs(nums[r] - x))
                r--;
            else 
                l++;
        }

        List<Integer> li = new ArrayList<>();
        for(int i = l ; i <= r ; i++)
            li.add(nums[i]);
        return li;
    }
}