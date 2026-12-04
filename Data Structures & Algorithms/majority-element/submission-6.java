class Solution {
    public int majorityElement(int[] nums) {
        int vote = 1;
        int a= nums[0];
        for(int i = 1 ; i < nums.length ; i++){
            if(a == nums[i]) vote++;
            else{
                vote--;
                if(vote == 0){
                    vote = 1;
                    a = nums[i];
                }
            }
        }
        return a;
    }
}