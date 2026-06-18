class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> hash = new HashMap<>();
        for(int i=0;i<n;i++){
            if(hash.containsKey(nums[i])){
                int x = hash.get(nums[i]);
                hash.put(nums[i], x+1);
            }else hash.put(nums[i], 1);
        }
        for(int i:hash.keySet()){
            int x = hash.get(i);
            if(x>1) return true;
        }
        return false;
    }
}