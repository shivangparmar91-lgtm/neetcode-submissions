class Solution {
    public int majorityElement(int[] nums) {
        int count = 1;
        int e = nums[0];

        for(int i = 1;i<nums.length;i++){
            if(nums[i] == e){
                count ++;
            }
            else {
                count--;
                if(count == 0){
                    e = nums[i];
                    count = 1;
                }
            }
        }

        return e;
    }
}