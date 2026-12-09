class Solution {
    public int mySqrt(int x) {
        long a = 0;
        long b = x;
        long res = 0;

        while(a <= b){
            long m = (a + b)/2;
            if(m*m > x)
                b = m -1;
            else if(m*m <= x){
                res = m;
                a = m + 1;
            }
        }
        return (int) res;
    }
}