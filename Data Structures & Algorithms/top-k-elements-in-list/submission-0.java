class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int n = nums.length;
        int []res = new int[k];
        
        // count freq of each element
        for(int e : nums){
            map.put(e, map.getOrDefault(e, 0) + 1);
        }

        ArrayList<Integer> list = new ArrayList<>(map.keySet());
        list.sort((a, b) -> 
          Integer.compare(map.get(b), map.get(a))
          );

        for(int i = 0; i < k; i++){
            res[i] = list.get(i);
        }
        return res;
    }
}
