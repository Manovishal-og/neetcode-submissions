class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int a = 0 ; 
        int b= numbers.length - 1;
        int sum = 0;
        while(a <= b){
            sum = numbers[a] + numbers[b];
            if(sum < target)
                a++;
            else if( sum > target)
                b--;
            else
                return new int[] {a + 1 , b+ 1};
            
        }
        return null;
    }
}
