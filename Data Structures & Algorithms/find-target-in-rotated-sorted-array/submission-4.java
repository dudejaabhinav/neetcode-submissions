class Solution {
    public int search(int[] nums, int target) {
        int offset = findMin(nums);
        int len = nums.length;
        int i = 0;
        int j = nums.length - 1;
        System.out.println(offset + " " + len + " " + i + " " + j);
        while(i <= j){
            int mid = (((i+j) / 2) + offset) >= len ? (((i+j) / 2) + offset) % len : (((i+j) / 2) + offset);
            System.out.println(mid + " " + i + " " + j);
            if(target == nums[mid]){
                return mid;
            } else if(target < nums[mid]){
                j = ((i+j) / 2) - 1;
            } else {
                i = ((i+j) / 2) + 1;
            }
        }
        return -1;
    }
    public int findMin(int[] nums) {
        int i = 0;
        int j = nums.length-1;
        int res = 0;
        while(i <= j){
            res = (i+j)/2;
            if(nums[i] > nums[j]){
                if(nums[res] > nums[j]){
                    i = res + 1;
                } else {
                    j = res;
                }
            } else {
                return i;
            }
        }
        return j;
    }
}
