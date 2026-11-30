class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int c1 = 0;
        int c2 = 0;
        int v1 = 0;
        int v2 = 0;
        for(int i = 0 ; i < nums.length ; i++){
            if(c1 == nums[i]){
                v1++;
                
            }
            else if(c2 == nums[i]) {
                v2++;
                
            }
            else if(v1 == 0){
                c1 = nums[i];
                v1 = 1;
            }
            else if(v2 == 0){
                c2 = nums[i];
                v2 = 1;
            }
            else{
                v1--;
                v2--;
            }
        }

        List<Integer> lis = new ArrayList<>();
        int n = nums.length;
        v1 = 0;
        v2 = 0;
        for(int i : nums){
            if(c1 == i) v1++;
            else if(c2 == i) v2++;
        }
        if(v1 > n/3) lis.add(c1);
        if (v2 > n/3) lis.add(c2);
        return lis;
    }
}