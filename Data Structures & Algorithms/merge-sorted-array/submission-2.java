class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = nums1.length - 1 ;
        int c = n - 1;
        int b = m - 1;

        while(b >= 0 && c >= 0){
            if(nums1[b] > nums2[c])
                nums1[i--] = nums1[b--];
            else
                nums1[i--] = nums2[c--];
        }

        while (c >= 0) 
            nums1[i--] = nums2[c--];
        


    }
}