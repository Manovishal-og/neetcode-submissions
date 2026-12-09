class Solution {
    public int search(int[] nums, int target) {
        int a = 0;
        int c = nums.length - 1 ;
        while(a  <= c){
            int mid = (a + c)/2;
            if(target == nums[mid])
                return mid;
            else if(target < nums[mid])
                c = mid - 1;
            else 
                a= mid + 1;
        }
        return -1;
    }
}
