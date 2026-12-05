class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i : nums)
            map.put(i , map.getOrDefault(i , 0) + 1);

        List<Integer> [] lis = new List[nums.length + 1];
        for(int key : map.keySet()){
            int fre = map.get(key);
            if(lis[fre] == null)
                lis[fre] = new ArrayList<>();
            lis[fre].add(key);            
        }

        int[] ans = new int[k];
        int index = 0;
        for(int i = nums.length ; i >= 0 ; i--){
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