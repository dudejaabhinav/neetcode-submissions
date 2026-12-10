class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<int []> prePostStack = new ArrayDeque<>();
        int[] post = new int [heights.length];
        int[] pre = new int[heights.length];
        for(int i=0; i<heights.length; i++){
            if(prePostStack.isEmpty()){
                pre[i] = i;
            } else if(prePostStack.peek()[1] < heights[i]){
                pre[i] = i;
            } else {
                int [] prePair = new int [2];
                while(!prePostStack.isEmpty() && prePostStack.peek()[1] >= heights[i]){
                    prePair = prePostStack.pop();
                }
                pre[i] = prePair[0];
                prePostStack.push(prePair);
            }
            prePostStack.push(new int[]{i, heights[i]});
        }
        prePostStack.clear();
        for(int i=heights.length-1; i>=0; i--){
            if(prePostStack.isEmpty()){
                post[i] = i;
            } else if(prePostStack.peek()[1] < heights[i]){
                post[i] = i;
            } else {
                int [] postPair = new int [2];
                while(!prePostStack.isEmpty() && prePostStack.peek()[1] >= heights[i]){
                    postPair = prePostStack.pop();
                }
                post[i] = postPair[0];
                prePostStack.push(postPair);
            }
            prePostStack.push(new int[]{i, heights[i]});
        }
        int maxArea = 0;
        for(int i=0; i<heights.length; i++){
            int currArea = heights[i] * (post[i] - pre[i] + 1);
            if(currArea > maxArea){
                maxArea = currArea;
            }   
        }
        return maxArea;
    }
}
