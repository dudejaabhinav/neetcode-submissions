class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        Set<Integer> numbers = new HashSet<>();
        for(int i = 0; i<nums.length; i++){
            numbers.add(nums[i]);
        }
        int maxLength = 1;
        int currLength = 1;
        for(int i = 0; i<nums.length; i++){
            if(numbers.contains(nums[i]-1)){
                continue;
            } else {
                int nextVal = nums[i]+1;
                while(numbers.contains(nextVal)){
                    currLength++;
                    nextVal++;
                }
                if(currLength > maxLength){
                    maxLength = currLength;
                }
                currLength=1;
            }
        }
        return maxLength;
    }
}
