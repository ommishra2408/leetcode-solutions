class Solution {
    public int pivotIndex(int[] nums) {
        int cs=0;
        int ts=0;

        for(int i=0;i<nums.length;i++){
            ts+=nums[i];
        }

        for(int i=0;i<nums.length;i++){
            if(cs==(ts-cs-nums[i])){
                return i;
            }
            cs+=nums[i];
        }
        return -1;
    }
}