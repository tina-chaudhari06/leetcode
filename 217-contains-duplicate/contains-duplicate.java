class Solution {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        int i = 0;

        while(i+1 < n){
            if(nums[i] == nums[i+1]){
                return true;
            }

            i++;
        }

        return false;
    }
}