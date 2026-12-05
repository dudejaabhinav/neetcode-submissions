class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int maxLength = 1;
        int currLength = 1;
        if(nums.length == 0){
            return 0;
        }
        for(int i=1; i<nums.length; i++){
            if(nums[i] == nums[i-1]){
                continue;
            }
            if(nums[i] == nums[i-1] + 1){
                currLength++;
                if(currLength > maxLength){
                    maxLength = currLength;
                }
            } else {
                currLength = 1;
            }
        }
        return maxLength;
    }
}
