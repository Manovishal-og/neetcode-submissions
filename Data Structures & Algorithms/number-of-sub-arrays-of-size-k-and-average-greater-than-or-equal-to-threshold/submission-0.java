class Solution {
    public int numOfSubarrays(int[] arr, int k, int t) {
        int l = 0;
        int r = 0;
        int count = 0;
        int sum = 0;
        while(r < k){
            sum += arr[r++];
        }
        if(sum/k >= t) count++;

        while(r < arr.length){
            sum -= arr[l++];
            sum += arr[r++];
            if(sum/k >= t) count++;
        }
        return count;

        
    }
}