class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> keys = new HashSet<>();

        int n = nums.length;

        for(int i = 0; i < n; i++){
            if(keys.contains(nums[i])){
                return true;
            }

            keys.add(nums[i]);
        }

        return false;
    }
}