class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int max = piles[piles.length-1];
        int min = 1;
        int res = 0;
        while(min <= max){
            int mid = (max + min) / 2;
            int hrNeeded = calculateHours(piles, mid);
            if(hrNeeded < 0){
                break;
            }
            if(hrNeeded <= h){
                res = mid;
                max = mid-1;
            } else {
                min = mid + 1;
            }
        }
        return res;
    }
    public int calculateHours(int [] piles, int speed){
        int total = 0;
        for(int i = 0; i<piles.length; i++){
            total += (piles[i] / speed) + (piles[i] % speed == 0 ? 0 : 1);
        }
        return total;
    }
}
