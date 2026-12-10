class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
      Map<Integer, Integer>map = new HashMap<>();
      for(int i=0;i<nums.length;i++){
         map.put(nums[i],i);
      }

      for(int i=0;i<operations.length;i++){
        int first = operations[i][0];
        int second = operations[i][1];
        if(map.containsKey(first) && !map.containsKey(second)){
            int idx = map.remove(first);
            nums[idx] = second;
            map.put(second, idx);
        }
      }
      return nums;

    }
}