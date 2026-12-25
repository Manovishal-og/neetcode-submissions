class Solution {
    public int maxProfit(int[] n) {
        int buy = n[0];
        int pro = 0;
        for(int i = 1  ; i < n.length ; i++){
            if(n[i] > buy) 
                pro = Math.max(pro , n[i] - buy);
            
            else 
                buy = n[i];
        }
        return pro;
    }
}
