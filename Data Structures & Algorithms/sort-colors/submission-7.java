class Solution {
    public void sortColors(int[] nums) {
        int l = 0 , i = 0 , r = nums.length - 1;
        while(l <= r){
            if(nums[l] == 0){
                swap(nums , l , i);
                i++;
            }
            else if(nums[l] == 2){
                swap(nums , l , r);
                r--;
                l--;
            }
            l++;
        }
    }
    private void swap(int[] nums , int l , int r){
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }
}