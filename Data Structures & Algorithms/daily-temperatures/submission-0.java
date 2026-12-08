class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> temps = new ArrayDeque<>();
        int [] res = new int[temperatures.length];
        for(int i=temperatures.length-1; i >= 0; i--){
            int count = 0;
            while(true){
                if(temps.isEmpty()){
                    count = 0;
                    temps.push(temperatures[i]);
                    break;
                } else if(temps.peek() <= temperatures[i]){
                    count++;
                    temps.pop();
                } else {
                    count++;
                    for(int j = 0; j<count; j++){
                        temps.push(temperatures[i]);
                    }
                    break;
                }
            }
            res[i] = count;
        }
        return res;
    }
}
