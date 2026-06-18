class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.merge(num, 1, Integer::sum);
        }
        List<Integer> freq[] = new List[nums.length +1];
       for(int i=0;i<freq.length;i++){
            freq[i] = new ArrayList<>();
       }
       for(Map.Entry<Integer, Integer> mp: count.entrySet()){
            freq[mp.getValue()].add(mp.getKey());
       }

        int[] ans = new int[k];
        int ind = 0;
        for (int i = freq.length-1;i>0 && ind<k; i--) {
            for(int x: freq[i]){
                ans[ind++] = x;
                if(ind==k) return ans;
            }
        }
        return ans;
    }
}