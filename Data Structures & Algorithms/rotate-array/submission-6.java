class Solution {
    public void rotate(int[] nums, int a) {
        int k = a % nums.length;
            swap(nums , 0 , nums.length - 1);
        swap(nums, 0 , k - 1);
        swap(nums , k , nums.length - 1);
    }

    private void swap(int[] nums , int a , int b){
        while(a < b){
            int temp = nums[a];
            nums[a] = nums[b];
            nums[b] = temp;
            a++;
            b--;
        }
    }
}