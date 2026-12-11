class Solution {
    public int findMin(int[] nums) {
        int i = 0;
        int j = nums.length-1;
        int res = 0;
        while(i < j){
            res = (i+j)/2;
            if(nums[i] > nums[j]){
                if(nums[res] > nums[j]){
                    i = res + 1;
                } else {
                    j = res;
                }
            } else {
                j = i;
                break;
            }
        }
        return nums[j];
    }
}
