class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> nums = new ArrayDeque<>();
        for(int i = 0; i<tokens.length; i++){
            int a, b;
            switch(tokens[i]){
                case "+":   
                    b = nums.pop();
                    a = nums.pop();
                    nums.push(a + b);
                    break;
                case "-":   
                    b = nums.pop();
                    a = nums.pop();
                    nums.push(a - b);
                    break;
                case "*":   
                    b = nums.pop();
                    a = nums.pop();
                    nums.push(a * b);
                    break;
                case "/":   
                    b = nums.pop();
                    a = nums.pop();
                    nums.push(a / b);
                    break;
                default:
                    nums.push(Integer.parseInt(tokens[i]));
                    break;
            }
        }
        return nums.pop();
    }
}
