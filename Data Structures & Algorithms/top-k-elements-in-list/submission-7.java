class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> count = new HashMap<>();
        for(int i : nums) {
            if(count.containsKey(i) ) count.put(i , count.get(i) + 1);
            else count.put(i , 1);
        }
        List<Integer>[] lis = new List[nums.length + 1];
        for(int key : count.keySet()){
            int freq = count.get(key);
            if(lis[freq] == null)
                lis[freq] = new ArrayList<>();
            lis[freq].add(key);
        }

        int[] ans = new int[k];
        int index = 0;
        for(int i = lis.length - 1; i >= 0 ; i--){
            if(lis[i] != null){
                for(int j : lis[i]){
                    ans[index++] = j;
                    if(index == k) return ans;
                }
            }
        }
        return ans;
    }

}