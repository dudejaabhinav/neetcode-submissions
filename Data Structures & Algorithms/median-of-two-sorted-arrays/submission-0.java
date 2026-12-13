class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int [] combined_nums = new int[nums1.length + nums2.length];
        int i1 = 0;
        int i2 = 0;
        int c = 0;
        while(i1 < nums1.length && i2 < nums2.length){
            if(nums1[i1] <= nums2[i2]){
                combined_nums[c] = nums1[i1];
                i1++;
            } else {
                combined_nums[c] = nums2[i2];
                i2++;
            }
            c++;
        }
        while(i1 < nums1.length){
            combined_nums[c] = nums1[i1];
            i1++;
            c++;
        }
        while(i2 < nums2.length){
            combined_nums[c] = nums2[i2];
            i2++;
            c++;
        }
        int len = combined_nums.length;
        if(len % 2 != 0){
            return combined_nums[len/2];
        }
        return (combined_nums[len/2 - 1] + combined_nums[len/2]) / 2.0;
    }
}
