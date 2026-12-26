class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;

         HashSet<Integer> set = new  HashSet<>();

        for(int i = 0;i<nums.length;i++){
            set.add(nums[i]);
        }

        int setLen = set.size();

        if(setLen == n){
            return false;
        }
        return true;
    }
}