class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> li = new ArrayList<>();
        for(int i = 0 ; i < nums.length - 2 ; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int a = i + 1;
            int b = nums.length - 1;
            while( a< b){
                int sum = nums[i] + nums[a] + nums[b];
                if(sum < 0) a++ ;
                else if( sum > 0) b--;
                else{
                    List <Integer> lis = new ArrayList<>();
                    lis.add(nums[i]);
                    lis.add(nums[a]);
                    lis.add(nums[b]);
                    li.add(lis);
                    while(a < b && nums[b] == nums[b-1]) b--;
                    while(a < b && nums[a] == nums[a+1] ) a++;
                    
                    a++;
                    b--;
                }
                
            }
        }
        return li;
    }
}
