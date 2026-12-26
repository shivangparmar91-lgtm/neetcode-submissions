class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;

         HashSet<Integer> set = new  HashSet<>();

        for(int i = 0;i<nums.length;i++){
            if(!set.add(nums[i])){
                return true;
            }
        }

        return false;
    }
}