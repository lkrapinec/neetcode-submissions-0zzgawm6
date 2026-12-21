class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0){
            return false;
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        Map<Integer, Integer> counts = new HashMap<>();

        for(int num : hand){
            int count = counts.getOrDefault(num, 0);
            if(count == 0){
                minHeap.offer(num);
            }
            counts.put(num ,count + 1);
        }

        while(!counts.isEmpty()){
            int curr = minHeap.peek();
            for(int i = 0; i < groupSize; i++){
                Integer count = counts.get(curr);
                if(count == null){
                    return false;
                }

                count--;
                if(count == 0){
                    counts.remove(curr);
                    minHeap.poll();
                }else{
                    counts.put(curr, count);
                }
                curr += 1;
            }
        }
        return true;
    }
}
