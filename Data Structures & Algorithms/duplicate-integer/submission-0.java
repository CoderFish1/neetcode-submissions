class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // storing freq of element in hashmap
        for(int e : nums){
            map.put(e, map.getOrDefault(e, 0) + 1);
        }

        for(int freq : map.values()){
            if(freq > 1){
                return true;
            }
        }
        return false;
    }
}