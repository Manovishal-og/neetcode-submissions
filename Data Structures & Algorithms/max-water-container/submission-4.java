class Solution {
    public int maxArea(int[] heights) {
        int a = 0;
        int b = heights.length - 1;
        int sum = 0;
        while(a < b){
            int h = Math.min(heights[a] , heights[b]);
            int q = b - a ;
            int area = h * q;
            if(heights[a] < heights[b]) a++;
            else b--;
            sum = Math.max(sum , area);
        }
        return sum;

    }
}
