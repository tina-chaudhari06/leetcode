class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> sum = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int need = target - nums[i];

            if(sum.containsKey(need)){
                return new int[]{sum.get(need), i};
            }

            sum.put(nums[i], i);
        }
        return new int[]{};
    }
}