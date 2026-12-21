class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0){
            return false;
        }

        TreeMap<Integer, Integer> counts = new TreeMap<>();

        for(int num : hand){
            int count = counts.getOrDefault(num, 0);
            counts.put(num ,count + 1);
        }

        while(!counts.isEmpty()){
            int curr = counts.firstKey();
            for(int i = 0; i < groupSize; i++){
                Integer count = counts.get(curr);
                if(count == null){
                    return false;
                }

                count--;
                if(count == 0){
                    counts.remove(curr);
                }else{
                    counts.put(curr, count);
                }
                curr += 1;
            }
        }
        return true;
    }
}
