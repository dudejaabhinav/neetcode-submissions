class Solution {
    public int trap(int[] height) {
        int [] post = new int[height.length];
        int [] pre = new int[height.length];
        pre[0] = 0;
        post[height.length-1] = 0;
        int preMax = 0;
        int postMax = 0;
        for(int i = 1; i < height.length; i++){
            if(height[i-1] > preMax){
                preMax = height[i-1];
            }
            pre[i] = preMax;
        }
        for(int i = height.length-2; i >= 0; i--){
            if(height[i+1] > postMax){
                postMax = height[i+1];
            }
            post[i] = postMax;
        }
        int result = 0;
        for(int i = 0; i < height.length; i++){
            result += Math.max(Math.min(pre[i], post[i]) - height[i], 0);
        }
        return result;
    }
}
