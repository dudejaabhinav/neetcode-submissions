class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Map<Integer, Integer> unsortedMap = new HashMap<>();
        for(int i = 0; i<position.length; i++){
            unsortedMap.put(position[i], speed[i]);
        }
        Map<Integer, Integer> sortedMap = unsortedMap.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder())) // Use Comparator.reverseOrder() inside for descending
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (oldValue, newValue) -> oldValue, // Merge function for duplicate keys
                LinkedHashMap::new                // Preserves the sorted order
            ));
        Deque<Double> timeStack = new ArrayDeque<>();
        sortedMap.forEach((pos, s) -> {
            double time = (double)(target - pos) / s;
            if(timeStack.isEmpty()){
                timeStack.push(time);
            } else if(timeStack.peek() < time){
                timeStack.push(time);
            }
        });
        return timeStack.size();
    }
}
