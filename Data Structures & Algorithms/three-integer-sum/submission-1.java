class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i<nums.length-2; i++){
            int j = i + 1;
            int k = nums.length-1;
            int target = - nums[i];
            while(j < k) {
                if(nums[j]+nums[k] == target){
                    if(!result.contains(List.of(nums[i], nums[j], nums[k])))
                    result.add(List.of(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                } else if (nums[j]+nums[k] > target){
                    k--;
                } else {
                    j++;
                }
            }
        }
        return result;
    }
}
