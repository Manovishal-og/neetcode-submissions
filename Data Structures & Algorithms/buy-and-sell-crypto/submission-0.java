class Solution {
    public int maxProfit(int[] n) {
        int buy = n[0];
        int pro = 0;
        for(int i = 1 ; i < n.length ; i++){
            pro = Math.max(n[i] - buy , pro);
            if(buy > n[i]){
                buy = n[i];
            }
        }
        return pro;
    }
}
